package com.example.rxjava;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.concurrent.TimeUnit;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {
    private TextView statusText, apiResult;
    private Button delayButton, fetchButton;
    private CompositeDisposable compositeDisposable = new CompositeDisposable();
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusText = findViewById(R.id.statusText);
        apiResult = findViewById(R.id.apiResult);
        delayButton = findViewById(R.id.delayButton);
        fetchButton = findViewById(R.id.fetchButton);

        // Retrofit setup
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
                .build();   
        apiService = retrofit.create(ApiService.class);

        delayButton.setOnClickListener(v -> startDelayTask());
        fetchButton.setOnClickListener(v -> fetchDataFromApi());
    }

    private void startDelayTask() {
        statusText.setText("Task started...");
        compositeDisposable.add(
                Observable.timer(2, TimeUnit.SECONDS)
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(aLong -> statusText.setText("Task completed!"))
        );
    }

    private void fetchDataFromApi() {
        apiResult.setText("Fetching data...");
        compositeDisposable.add(
                apiService.getPost()
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(post -> apiResult.setText("Title: " + post.getTitle() + "\nBody: " + post.getBody()),
                                throwable -> apiResult.setText("Error: " + throwable.getMessage()))
        );
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        compositeDisposable.clear();
    }
}