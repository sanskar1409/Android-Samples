package com.example.assesment;

import android.database.Cursor;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import android.Manifest;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.POST;

public class MainActivity extends AppCompatActivity {

    private static final int PERMISSION_REQUEST_CODE = 100;
    private static final String TAG = "CalendarApp";

    private SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Request permission
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_CALENDAR) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_CALENDAR}, PERMISSION_REQUEST_CODE);
        } else {
            startProcess();
        }
    }

    // Handle permission result
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            startProcess();
        } else {
            Log.e(TAG, "Permission Denied");
        }
    }

    private void startProcess() {

        DBHelper dbHelper = new DBHelper(this);
        database = dbHelper.getWritableDatabase();

        //Fetch calendar events
        List<CalendarEvent> events = getCalendarEvents(this);

        //Insert into SQLite
        for (CalendarEvent event : events) {
            insertEvent(event);
        }

        //Retrieve from SQLite
        List<CalendarEvent> storedEvents = getAllEvents();

        //Upload to server
        uploadEventsToServer(storedEvents);
    }

    // Fetch calendar events
    private List<CalendarEvent> getCalendarEvents(Context context) {
        List<CalendarEvent> events = new ArrayList<>();
        Cursor cursor = context.getContentResolver().query(
                CalendarContract.Events.CONTENT_URI,
                new String[]{CalendarContract.Events._ID, CalendarContract.Events.TITLE,
                        CalendarContract.Events.DTSTART, CalendarContract.Events.DTEND},
                null, null, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                long id = cursor.getLong(0);
                String title = cursor.getString(1);
                long start = cursor.getLong(2);
                long end = cursor.getLong(3);
                events.add(new CalendarEvent(id, title, start, end));
            }
            cursor.close();
        }
        return events;
    }

    // Insert into SQLite
    private void insertEvent(CalendarEvent event) {
        ContentValues values = new ContentValues();
        values.put("id", event.id);
        values.put("title", event.title);
        values.put("startTime", event.startTime);
        values.put("endTime", event.endTime);
        database.insert("events", null, values);
    }

    // Retrieve from SQLite
    private List<CalendarEvent> getAllEvents() {
        List<CalendarEvent> events = new ArrayList<>();
        Cursor cursor = database.rawQuery("SELECT * FROM events", null);
        if (cursor.moveToFirst()) {
            do {
                events.add(new CalendarEvent(
                        cursor.getLong(0),
                        cursor.getString(1),
                        cursor.getLong(2),
                        cursor.getLong(3)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return events;
    }

    // Upload to server using Retrofit
    private void uploadEventsToServer(List<CalendarEvent> events) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://yourserver.com/api/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);
        Call<Void> call = apiService.uploadEvents(events);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Log.d(TAG, "Upload Success");
                } else {
                    Log.d(TAG, "Upload Failed: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.e(TAG, "Error: " + t.getMessage());
            }
        });
    }


    // SQLite Helper
    private static class DBHelper extends SQLiteOpenHelper {
        public DBHelper(Context context) {
            super(context, "calendarDB", null, 1);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE events(id INTEGER PRIMARY KEY, title TEXT, startTime LONG, endTime LONG)");
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS events");
            onCreate(db);
        }
    }

    // Model class
    public static class CalendarEvent {
        long id;
        String title;
        long startTime;
        long endTime;

        public CalendarEvent(long id, String title, long startTime, long endTime) {
            this.id = id;
            this.title = title;
            this.startTime = startTime;
            this.endTime = endTime;
        }
    }

    // Retrofit API interface
    interface ApiService {
        @POST("uploadEvents")
        Call<Void> uploadEvents(@Body List<CalendarEvent> events);
    }
}