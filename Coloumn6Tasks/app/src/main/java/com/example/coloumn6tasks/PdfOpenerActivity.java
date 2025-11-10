package com.example.coloumn6tasks;

import static android.content.Intent.getIntent;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PdfOpenerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = getIntent();
        Uri data = intent.getData();
        if (data != null) {
            Toast.makeText(this, "Opening PDF: " + data.toString(), Toast.LENGTH_LONG).show();
            // Handle PDF opening logic here
            Log.i("Pdf", "PDF File is being Opened");
        }
    }
}

