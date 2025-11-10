package com.example.systembrexample;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import android.widget.Toast;

public class NetworkChangeReceiver extends BroadcastReceiver {


    @Override
    public void onReceive(Context context, Intent intent){
    boolean isConnected = false;

        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm != null) {
            NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
            isConnected = activeNetwork != null && activeNetwork.isConnected();
        }

        String status;
        if (isConnected) {
            status = "Online";
        } else {
            status = "Offline";
        }

        Log.d("NetworkReceiverDemo", "Network status: " + status);
        Toast.makeText(context, "Network status: " + status, Toast.LENGTH_SHORT).show();
    }
}