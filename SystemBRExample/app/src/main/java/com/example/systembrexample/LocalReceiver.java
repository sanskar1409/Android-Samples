package com.example.systembrexample;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

public class LocalReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String message = intent.getStringExtra("message");
        Log.d("LocalReceiver", "Received message: " + message);
        Toast.makeText(context, "Received: " + message, Toast.LENGTH_SHORT).show();
    }
}
