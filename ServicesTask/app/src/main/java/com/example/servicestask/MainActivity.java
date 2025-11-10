package com.example.servicestask;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate");

        Button startForeground = findViewById(R.id.startForeground);

        Button stopForeground = findViewById(R.id.stopForeground);
        Button startBackground = findViewById(R.id.startBackground);
        Button stopBackground = findViewById(R.id.stopBackground);

        startForeground.setOnClickListener(v -> askNotificationPermission());

        stopForeground.setOnClickListener(v -> {
            Intent intent = new Intent(this, ForegroundService.class);
            stopService(intent);
        });

        startBackground.setOnClickListener(v -> {
            Intent intent = new Intent(this, BackgroundService.class);
            startService(intent);
        });

        stopBackground.setOnClickListener(v -> {
            Intent intent = new Intent(this, BackgroundService.class);
            stopService(intent);
        });
    }


            private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted ->
            {
                    if (isGranted) {

                        startForegroundService();
                    } else {
                        Log.d(TAG, "Notification permission denied");
                    }
            });
                private void startForegroundService() {
                    Intent serviceIntent = new Intent(this, ForegroundService.class);
                    ContextCompat.startForegroundService(this, serviceIntent);
                }

            private void askNotificationPermission() {

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) ==
                            PackageManager.PERMISSION_GRANTED) {
                        startForegroundService();
                    } else {
                        requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
                    }
                } else {
                    startForegroundService();
                }
            }


    }