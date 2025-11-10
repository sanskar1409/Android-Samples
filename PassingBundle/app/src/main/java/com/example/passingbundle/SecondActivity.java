package com.example.passingbundle;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    TextView tvResult;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        tvResult = findViewById(R.id.tvResult);


        Bundle bundle = getIntent().getBundleExtra("user_bundle");

        if (bundle != null) {
            String firstName = bundle.getString("key_first_name");
            String lastName = bundle.getString("key_last_name");
            String color = bundle.getString("key_color");
            String result = "First Name: " + firstName + "\n"
                    + "Last Name: " + lastName + "\n"
                    + "Favorite Color: " + color;
            tvResult.setText(result);
        }
    }
}