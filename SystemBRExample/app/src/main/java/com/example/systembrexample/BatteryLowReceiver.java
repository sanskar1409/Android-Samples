package com.example.systembrexample;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

public class BatteryLowReceiver extends BroadcastReceiver {


        @Override
        public void onReceive(Context context, Intent intent) {
            Log.d("BatteryReceiverDemo", "Battery is low!");
            Toast.makeText(context, "Battery is low!", Toast.LENGTH_LONG).show();
        }

}