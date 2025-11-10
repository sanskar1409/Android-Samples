package com.example.passingarraysofsimpledatatypes;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
public class FirstActivity extends AppCompatActivity {
    EditText etHobbies, etNumbers;
    Button btnSend;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);
        etHobbies = findViewById(R.id.etHobbies);
        etNumbers = findViewById(R.id.etNumbers);
        btnSend = findViewById(R.id.btnSend);
        btnSend.setOnClickListener(v -> {

            String hobbiesInput = etHobbies.getText().toString();
            String numbersInput = etNumbers.getText().toString();

            String[] hobbiesArray = hobbiesInput.split(",");
            String[] numStrings = numbersInput.split(",");

            int[] numbersArray = new int[numStrings.length];
            for (int i = 0; i < numStrings.length; i++) {
                try {
                    numbersArray[i] = Integer.parseInt(numStrings[i].trim());
                } catch (NumberFormatException e) {
                    numbersArray[i] = 0;
                }
            }

            Intent intent = new Intent(FirstActivity.this, SecondActivity.class);
            intent.putExtra("hobbies", hobbiesArray);
            intent.putExtra("numbers", numbersArray);
            startActivity(intent);
        });
    }
}
