package com.example.systembrexample;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

public class MainActivity extends AppCompatActivity {

    BatteryLowReceiver batteryLowReceiver = new BatteryLowReceiver();
    NetworkChangeReceiver networkChangeReceiver = new NetworkChangeReceiver();

    CustomBroadcastReceiver customBroadcastReceiver = new CustomBroadcastReceiver();

    LocalReceiver localReceiver = new LocalReceiver();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        // Register network change receiver
        IntentFilter filter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        registerReceiver(networkChangeReceiver, filter);

        // Register battery low receiver
        IntentFilter batteryFilter = new IntentFilter(Intent.ACTION_BATTERY_LOW);
        registerReceiver(batteryLowReceiver, batteryFilter);


        // Register custom broadcast
        ContextCompat.registerReceiver(this, customBroadcastReceiver, new IntentFilter("com.example.broadcastreceiverdemo.CUSTOM_ACTION"),
                ContextCompat.RECEIVER_NOT_EXPORTED
        );

        // Send custom broadcast with data
        Intent intent = new Intent("com.example.broadcastreceiverdemo.CUSTOM_ACTION");
        intent.setPackage(getPackageName());
        intent.putExtra("name", "Sanskar");
        intent.putExtra("number", 123);
        sendBroadcast(intent);

        //Register Local Broadcast
        IntentFilter local = new IntentFilter("com.example.LOCAL_BROADCAST");
        LocalBroadcastManager.getInstance(this).registerReceiver(localReceiver, local);

        //Send Local Broadcast
        Intent newIntent = new Intent("com.example.LOCAL_BROADCAST");
        newIntent.putExtra("message", "Hello from LocalBroadcast!");
        LocalBroadcastManager.getInstance(this).sendBroadcast(newIntent);

    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(batteryLowReceiver);
        unregisterReceiver(networkChangeReceiver);
        unregisterReceiver(customBroadcastReceiver);
        LocalBroadcastManager.getInstance(this).unregisterReceiver(localReceiver);
    }

}