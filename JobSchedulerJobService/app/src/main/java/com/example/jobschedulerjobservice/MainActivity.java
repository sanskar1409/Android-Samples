package com.example.jobschedulerjobservice;

import android.os.Bundle;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final int JOB_ID = 101;
    private JobScheduler jobScheduler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button scheduleJobBtn = findViewById(R.id.scheduleJobBtn);
        Button cancelJobBtn = findViewById(R.id.cancelJobBtn);

        jobScheduler = (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);

        scheduleJobBtn.setOnClickListener(v -> scheduleJob());
        cancelJobBtn.setOnClickListener(v -> cancelJob());
    }

    private void scheduleJob() {
        ComponentName componentName = new ComponentName(this, MyJobService.class);

        JobInfo jobInfo = new JobInfo.Builder(JOB_ID, componentName)
                .setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY)
                .setRequiresCharging(true)
                .setMinimumLatency(1000)
                .build();


        if (jobScheduler != null) {
            jobScheduler.schedule(jobInfo);
        }
    }

    private void cancelJob() {
        if (jobScheduler != null) {
            jobScheduler.cancel(JOB_ID);
        }
    }
}