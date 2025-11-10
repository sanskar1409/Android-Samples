package com.example.synctask;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.Callback;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "HTTPDemo";
    TextView responseTextView;
    TextView responseTextView1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        responseTextView = findViewById(R.id.responseTextView);
        responseTextView1 = findViewById(R.id.responseTextView1);

        Button syncButton = findViewById(R.id.syncButton);
        Button asyncButton = findViewById(R.id.asyncButton);

        syncButton.setOnClickListener(view -> new Thread(() -> makeSynchronousGetRequest("https://jsonplaceholder.typicode.com/posts/1")).start());
        asyncButton.setOnClickListener(view -> makeAsyncGetRequest("https://jsonplaceholder.typicode.com/posts/1"));
    }

    private void makeSynchronousGetRequest(String urlString) {
        try {

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();
            conn.disconnect();

            runOnUiThread(() -> responseTextView.setText("Response:\n" + response));

        } catch (Exception e) {
            runOnUiThread(() -> responseTextView.setText("Error:\n" + e.getMessage()));
        }
    }

    private void makeAsyncGetRequest(String urlString) {

        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder()
                .url(urlString)
                .build();

        client.newCall(request).enqueue(new Callback() {

            @Override
            public void onFailure(Request request, IOException e) {
                runOnUiThread(() -> responseTextView1.setText("Error:\n" + e.getMessage()));
            }

            @Override
            public void onResponse(Response response) throws IOException {
                if (response.isSuccessful()) {
                    runOnUiThread(() -> responseTextView1.setText("Response:\n" + response));
                } else {
                    runOnUiThread(() -> responseTextView1.setText("Unexpected response code: " + response.code()));
                }
            }
        });
    }
}