package com.example.threadclassandrunnable;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView statusText1;
    private TextView statusText2;
    private TextView statusText3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusText1 = findViewById(R.id.statusText1);
        statusText2 = findViewById(R.id.statusText2);
        statusText3 = findViewById(R.id.statusText3);

        Button startThreadsBtn = findViewById(R.id.startThreadsBtn);

        startThreadsBtn.setOnClickListener(v -> startDemo());
    }

    private void startDemo() {
        // Thread using Thread class
        Thread thread1 = new Thread() {
            @Override
            public void run() {

                try {
                    setName("CustomThread1");
                    setPriority(Thread.MAX_PRIORITY);
                    updateStatusT("Normal Thread Name: " + getName() + ", Priority: " + getPriority());
                    for (int i = 1; i <= 5; i++) {
                        updateStatusT("Normal Count: " + i);
                        Thread.sleep(1000);
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                updateStatusT("Normal Thread is finished");
            }
        };

        // Thread using Runnable interface
        Runnable runnableTask = () -> {

            Thread current = Thread.currentThread();

            try {
                current.setName("RunnableThread");
                current.setPriority(Thread.NORM_PRIORITY);
                updateStatusR("Runnable Thread Name: " + current.getName() + ", Priority: " + current.getPriority());
                for (int i = 1; i <= 5; i++) {
                    updateStatusR("Runnable Count: " + i);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            updateStatusR("Runnable Thread is finished");
        };

        Thread thread2 = new Thread(runnableTask);

        // Start threads
        thread1.start();
        thread2.start();

        new Thread(() -> {
            try {
                thread1.join();
                thread2.join();
                updateStatusJ("Both threads completed. isAlive? Thread1: " + thread1.isAlive() + ", Thread2: " + thread2.isAlive());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void updateStatusT(String message) {
        runOnUiThread(() -> statusText1.append("\n" + message));
    }
    private void updateStatusR(String message) {
        runOnUiThread(() -> statusText2.append("\n" + message));
    }
    private void updateStatusJ(String message) {
        runOnUiThread(() -> statusText3.append("\n" + message));
    }
}
