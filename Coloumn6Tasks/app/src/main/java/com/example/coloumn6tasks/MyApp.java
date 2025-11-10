package com.example.coloumn6tasks;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;

public class MyApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        Log.d("MyApp", "App Started");

        try {
            ApplicationInfo appInfo = getPackageManager()
                    .getApplicationInfo(getPackageName(), PackageManager.GET_META_DATA);
            String configValue = appInfo.metaData.getString("com.example.myapp.CONFIG_VALUE");
            Log.d("MyApp", "Config Value: " + configValue);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }

    }
}
