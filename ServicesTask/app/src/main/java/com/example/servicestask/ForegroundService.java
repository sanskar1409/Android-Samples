package com.example.servicestask;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import java.util.Date;


public class ForegroundService extends Service {

            private static final String CHANNEL_ID = "ForegroundServiceChannel";
            private static final String TAG = "ForegroundService";
            private Thread thread;
            private boolean isRunning = true;

        @Override
        public void onCreate() {
            super.onCreate();
            Log.d(TAG, "onCreate");
        }

        @Override
        public int onStartCommand(Intent intent, int flags, int startId) {
            Log.d(TAG, "onStartCommand");

                createNotificationChannel();

                Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setContentTitle("Foreground Service")
                        .setContentText("Running task in simple thread...")
                        .setSmallIcon(android.R.drawable.sym_def_app_icon)
                        .build();

                startForeground(1, notification);

                thread = new Thread(() -> {
                    while (isRunning) {
                        Log.d(TAG, "Task running at: " + new Date());
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                });
                thread.start();

            return START_STICKY;
        }

        @Override
        public void onDestroy() {
            Log.d(TAG, "onDestroy");
            isRunning = false;
            if (thread != null && thread.isAlive()) {
                thread.interrupt();
            }
            super.onDestroy();
        }

        @Nullable
        @Override
        public IBinder onBind(Intent intent) {
            return null;
        }

        private void createNotificationChannel() {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel serviceChannel = new NotificationChannel(
                        CHANNEL_ID,
                        "Foreground Service Channel",
                        NotificationManager.IMPORTANCE_HIGH
                );
                NotificationManager manager = getSystemService(NotificationManager.class);
                if (manager != null) {
                    manager.createNotificationChannel(serviceChannel);
                }
            }
        }
}

