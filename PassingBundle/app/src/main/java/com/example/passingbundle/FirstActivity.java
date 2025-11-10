package com.example.passingbundle;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class FirstActivity extends AppCompatActivity {
    EditText etFirstName, etLastName, etColor;
    Button btnSend;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etColor = findViewById(R.id.etColor);
        btnSend = findViewById(R.id.btnSend);
        btnSend.setOnClickListener(v -> {


            String firstName = etFirstName.getText().toString();
            String lastName = etLastName.getText().toString();
            String color = etColor.getText().toString();


            Bundle bundle = new Bundle();
            bundle.putString("key_first_name", firstName);
            bundle.putString("key_last_name", lastName);
            bundle.putString("key_color", color);

            Intent intent = new Intent(FirstActivity.this, SecondActivity.class);
            intent.putExtra("user_bundle", bundle);

            startActivity(intent);
        });
    }
}
/*

*/