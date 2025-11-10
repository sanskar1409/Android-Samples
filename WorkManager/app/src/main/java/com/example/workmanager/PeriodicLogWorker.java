package com.example.workmanager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class PeriodicLogWorker extends Worker {
        public PeriodicLogWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
            super(context, workerParams);
        }
        @NonNull
        @Override
        public Result doWork() {
            Log.i("PeriodicLogWorker", "Battery level check required. Connect to a Charger");
            return Result.success();
        }

}