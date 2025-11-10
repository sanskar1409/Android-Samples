package com.example.asynctaskexamplebgtask;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.os.AsyncTask;
import android.util.Log;
import android.widget.Button;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "TimestampLogger";
    private TimestampTask timestampTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button startButton = findViewById(R.id.startButton);
        Button stopButton = findViewById(R.id.stopButton);

        startButton.setOnClickListener(v -> {
            if (timestampTask == null || timestampTask.getStatus() == AsyncTask.Status.FINISHED) {
                timestampTask = new TimestampTask();
                timestampTask.execute();
            }
        });

        stopButton.setOnClickListener(v -> {
            if (timestampTask != null && timestampTask.getStatus() == AsyncTask.Status.RUNNING) {
                timestampTask.cancel(true);
            }
        });

    }

    private static class TimestampTask extends AsyncTask<Void, String, Void> {

        @Override
        protected void onPreExecute() {
            //Here you can perform any necessary setup before the task is executed
            Log.d(TAG, "onPreExecute: Task is starting"+Thread.currentThread().getId());
        }

        @Override
        protected Void doInBackground(Void... voids) {
            //This method performs the actual background task
            Log.d(TAG, "doInBackground: Task is running"+Thread.currentThread().getId());

            while (!isCancelled()) {
                String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
                publishProgress("Current Timestamp: " + timestamp);

                try {
                    Thread.sleep(7500);
                } catch (InterruptedException e) {
                    Log.e(TAG, "Sleep interrupted", e);
                    break;
                }
            }

            return null;
        }

        @Override
        //This method is called on the UI thread to update the UI with the progress
        protected void onProgressUpdate(String... values) {
            Log.d(TAG, "onProgressUpdate: " + values[0]);
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            //Here you can perform any necessary cleanup after the task is completed
            Log.d(TAG, "onPostExecute: Task completed");
        }

        @Override
        protected void onCancelled() {
            //Here you can perform any necessary cleanup when the task is cancelled
            super.onCancelled();
            Log.d(TAG, "onCancelled: Task was cancelled");
        }
    }
}
