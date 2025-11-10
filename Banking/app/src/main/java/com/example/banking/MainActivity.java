package com.example.banking;

import android.app.ActivityManager;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {


    EditText etUsername, etPassword;
    EditText etName, etAccountNumber, etCardDetails;
    Button btnSubmit, btnSwitchMode;
    boolean isSignUpMode = false;
    String loginUsername = "";
    String loginPassword = "";
    String regUsername = "";
    String regPassword = "";
    String regName = "";
    String regAccountNumber = "";
    String regCardDetails = "";
    LinearLayout signUpExtraFields;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etName = findViewById(R.id.etName);
        etAccountNumber = findViewById(R.id.etAccountNumber);
        etCardDetails = findViewById(R.id.etCardDetails);

        btnSubmit = findViewById(R.id.btnSubmit);
        btnSwitchMode = findViewById(R.id.btnSwitchMode);

        signUpExtraFields = findViewById(R.id.signUpExtraFields);

        btnSwitchMode.setOnClickListener(v -> {
            isSignUpMode = !isSignUpMode;
            if (isSignUpMode) {
                signUpExtraFields.setVisibility(View.VISIBLE);
                btnSubmit.setText("Sign Up");
                btnSwitchMode.setText("Switch to Login");
            } else {
                signUpExtraFields.setVisibility(View.GONE);
                btnSubmit.setText("Login");
                btnSwitchMode.setText("Switch to Sign Up");
            }
        });

        btnSubmit.setOnClickListener(v -> {
            if (isSignUpMode) {
                // Collect Sign Up details
                regUsername = etUsername.getText().toString();
                regPassword = etPassword.getText().toString();
                regName = etName.getText().toString();
                regAccountNumber = etAccountNumber.getText().toString();
                regCardDetails = etCardDetails.getText().toString();

            } else {
                // Collect Login details
                loginUsername = etUsername.getText().toString();
                loginPassword = etPassword.getText().toString();
            }
            String url = "https://your-api-endpoint.com";
            RequestQueue queue = Volley.newRequestQueue(MainActivity.this);
            StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                    response -> {
                        Toast.makeText(MainActivity.this, "Response: " + response, Toast.LENGTH_LONG).show();
                    },
                    error -> {
                        Toast.makeText(MainActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_LONG).show();
                    }) {
                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<>();

                    if (isSignUpMode) {
                        params.put("username", regUsername);
                        params.put("password", regPassword);
                        params.put("name", regName);
                        params.put("account_number", regAccountNumber);
                        params.put("card_details", regCardDetails);
                    } else {
                        params.put("username", loginUsername);
                        params.put("password", loginPassword);
                    }

                    return params;
                }
            };

            queue.add(stringRequest);
        });
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
