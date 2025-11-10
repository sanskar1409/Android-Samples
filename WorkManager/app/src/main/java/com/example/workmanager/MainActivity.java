package com.example.workmanager;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button periodicButton = findViewById(R.id.button_periodic);
        periodicButton.setOnClickListener(v -> setupPeriodicWork());


        Button oneTimeButton = findViewById(R.id.button_one_time);
        oneTimeButton.setOnClickListener(v -> setupOneTimeWork());
        }

    private void setupPeriodicWork() {

                Constraints constraints = new Constraints.Builder()
                        .setRequiresBatteryNotLow(false)
                        .build();

                PeriodicWorkRequest periodicWorkRequest = new PeriodicWorkRequest.Builder(PeriodicLogWorker.class, 15, TimeUnit.MINUTES)
                        .setConstraints(constraints)
                        .build();

                WorkManager.getInstance(this).enqueueUniquePeriodicWork("batteryLowWork", ExistingPeriodicWorkPolicy.KEEP, periodicWorkRequest);

                Log.i("PeriodicLogWorker", "Periodic work for low battery check is set.");
            }
    private void setupOneTimeWork() {

        Constraints constraints = new Constraints.Builder()
                .setRequiresCharging(true)
                .build();

        OneTimeWorkRequest oneTimeWorkRequest = new OneTimeWorkRequest.Builder(com.example.workmanager.OneTimeWorkRequest.class)
                .setConstraints(constraints)
                .setInitialDelay(10, TimeUnit.SECONDS)
                .build();

        WorkManager.getInstance(this).enqueue(oneTimeWorkRequest);

        Log.i("OneTimeLogWorker", "One-time work set to run in 10 seconds if charging.");
    }
}