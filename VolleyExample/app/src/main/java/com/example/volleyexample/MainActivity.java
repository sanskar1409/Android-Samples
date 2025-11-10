package com.example.volleyexample;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button getButton = findViewById(R.id.getButton);
        Button postButton = findViewById(R.id.postButton);

        RequestQueue queue = Volley.newRequestQueue(this);
        String url = "https://jsonplaceholder.typicode.com/posts/1";

        // GET Request
        getButton.setOnClickListener(view -> {
            StringRequest stringRequest = new StringRequest(Request.Method.GET, url, response -> Log.d("Volley", "GET Response: " + response),
                    error -> Log.e("Volley", "GET Error: " + error.toString()));
            queue.add(stringRequest);
        });

        // POST Request
        postButton.setOnClickListener(view -> {
            StringRequest postRequest = new StringRequest(Request.Method.POST, url, response -> Log.d("Volley", "POST Response: " + response),
                    error -> Log.e("Volley", "POST Error: " + error.toString())) {
                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<>();
                    params.put("key1", "value1");
                    params.put("key2", "value2");
                    return params;
                }
            };
            queue.add(postRequest);
        });
    }
}