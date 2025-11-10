package com.example.savingandrestoringinstancestate;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.TextView;


public class MainActivity extends AppCompatActivity {

    private int counter = 0;
    private TextView counterTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        counterTextView = findViewById(R.id.counterTextView);
        Button incrementButton = findViewById(R.id.incrementButton);

        // Restore counter if available
        if (savedInstanceState != null) {
            counter = savedInstanceState.getInt("counter_value", 0);
        }

        counterTextView.setText(String.valueOf(counter));

        incrementButton.setOnClickListener(v -> {
            counter++;
            counterTextView.setText(String.valueOf(counter));
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("counter_value", counter);
    }
}