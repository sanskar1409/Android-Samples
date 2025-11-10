package com.example.servicestask;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.Date;


public class BackgroundService extends Service {

        private static final String TAG = "BackgroundService";
        private Thread thread;
        private boolean isRunning = true;

        @Override
        public void onCreate() {
            super.onCreate();
            Log.d(TAG, "onCreate");

            thread = new Thread(() -> {
                while (isRunning) {
                    String timestamp = new Date().toString();
                    Log.d(TAG, "Timestamp: " + timestamp);
                    try {
                        Thread.sleep(15000); // every 15 seconds
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            });
        }

        @Override
        public int onStartCommand(Intent intent, int flags, int startId) {
            Log.d(TAG, "onStartCommand");
            if (thread != null && !thread.isAlive()) {
                thread.start();
            }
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
    }

