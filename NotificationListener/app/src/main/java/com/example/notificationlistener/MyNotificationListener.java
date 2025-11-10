package com.example.notificationlistener;

import android.content.Intent;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;

public class MyNotificationListener extends NotificationListenerService {
    private static final String TAG = "MyNotificationListener";

    public final class Actions {
        public static final String ACTION_NOTIFICATION_EVENT =
                "com.example.notificationlistener.NOTIFICATION_EVENT";
        private Actions() {}
    }
    @Override
    public void onListenerConnected() {
        Log.d(TAG, "Notification Listener Connected");
    }

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        String packageName = sbn.getPackageName();
        String title = sbn.getNotification().extras.getString("android.title");
        String text  = sbn.getNotification().extras.getString("android.text");

        Intent intent = new Intent(Actions.ACTION_NOTIFICATION_EVENT);
        intent.setPackage(getPackageName());
        intent.putExtra("title", title);
        intent.putExtra("text", text);
        intent.putExtra("package", packageName);

        sendBroadcast(intent);
    }

    @Override
    public void onNotificationRemoved(StatusBarNotification sbn) {
        Log.d(TAG, "Notification Removed from: " + sbn.getPackageName());
    }
}
