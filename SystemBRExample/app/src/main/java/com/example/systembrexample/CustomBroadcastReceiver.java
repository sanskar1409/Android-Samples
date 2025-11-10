package com.example.systembrexample;


import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

public class CustomBroadcastReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String name = intent.getStringExtra("name");
        int number = intent.getIntExtra("number", -1);

        String message = "Received: Name = " + name + ", Number = " + number;
        Log.d("CustomBroadcastDemo", message);
        Toast.makeText(context, message, Toast.LENGTH_LONG).show();
    }
}

