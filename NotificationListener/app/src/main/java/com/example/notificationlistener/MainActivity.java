package com.example.notificationlistener;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;

import androidx.annotation.RequiresPermission;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TEST_CHANNEL_ID = "demo_channel";
    private static final int TEST_NOTIFICATION_ID = 1001;

    private final ArrayList<NotificationItem> notifications = new ArrayList<>();
    private NotificationAdapter adapter;

    private BroadcastReceiver notificationReceiver;

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnEnableAccess = findViewById(R.id.btnEnableAccess);
        btnEnableAccess.setOnClickListener(v ->
                startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)));

        Button btnSendTest = findViewById(R.id.btnSendTest);
        btnSendTest.setOnClickListener(v -> sendTestNotification());

        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new NotificationAdapter(notifications);
        rv.setAdapter(adapter);

        // Define the receiver instance
        notificationReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                if (!MyNotificationListener.Actions.ACTION_NOTIFICATION_EVENT.equals(intent.getAction())) return;

                String title = intent.getStringExtra("title");
                String text  = intent.getStringExtra("text");
                String pkg   = intent.getStringExtra("package");

                notifications.add(new NotificationItem(title, text, pkg));
                adapter.notifyItemInserted(notifications.size() - 1);
            }
        };

        createTestChannelIfNeeded();
    }

    @Override
    protected void onStart() {
        super.onStart();
        // Always specify exported-ness with compat API (Lint-safe on all APIs)
        IntentFilter filter = new IntentFilter(MyNotificationListener.Actions.ACTION_NOTIFICATION_EVENT);
        ContextCompat.registerReceiver(
                this,
                notificationReceiver,
                filter,
                ContextCompat.RECEIVER_NOT_EXPORTED
        );
    }

    @Override
    protected void onStop() {
        super.onStop();
        try {
            unregisterReceiver(notificationReceiver);
        } catch (IllegalArgumentException ignored) {}
    }

    private void createTestChannelIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(
                    TEST_CHANNEL_ID,
                    "Demo Channel",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            ch.setDescription("Channel for demo test notifications");
            NotificationManager nm = getSystemService(NotificationManager.class);
            nm.createNotificationChannel(ch);
        }
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    private void sendTestNotification() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, TEST_CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Demo Title")
                .setContentText("This is a test notification")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        NotificationManagerCompat.from(this).notify(TEST_NOTIFICATION_ID, builder.build());
    }
}