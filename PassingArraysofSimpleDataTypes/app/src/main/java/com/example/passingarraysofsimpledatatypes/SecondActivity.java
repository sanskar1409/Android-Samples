package com.example.passingarraysofsimpledatatypes;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
public class SecondActivity extends AppCompatActivity {
    TextView tvHobbies, tvNumbers;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        tvHobbies = findViewById(R.id.tvHobbies);
        tvNumbers = findViewById(R.id.tvNumbers);

        String[] hobbiesArray = getIntent().getStringArrayExtra("hobbies");
        int[] numbersArray = getIntent().getIntArrayExtra("numbers");

        if (hobbiesArray != null) {
            StringBuilder hobbiesBuilder = new StringBuilder();
            for (String hobby : hobbiesArray) {
                hobbiesBuilder.append(hobby.trim()).append("\n");
            }
            tvHobbies.setText("Hobbies: \n" + hobbiesBuilder.toString());
        }
        if (numbersArray != null) {
            StringBuilder numbersBuilder = new StringBuilder();
            for (int num : numbersArray) {
                numbersBuilder.append(num).append("\n");
            }
            tvNumbers.setText("Favorite Numbers: \n" + numbersBuilder.toString());
        }
    }
}