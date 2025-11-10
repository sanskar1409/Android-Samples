package com.example.kotlincoroutines

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class MainActivity : AppCompatActivity() {

    private lateinit var textView: TextView
    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textView = findViewById(R.id.textView)

        // 1. Launch coroutine with exception handling
        val handler = CoroutineExceptionHandler { _, exception ->
            textView.text = "Error: ${exception.message}"
        }

        scope.launch(handler) {
            textView.text = "Loading..."

            // 2. Async/Await example
            val deferredData = async(Dispatchers.IO) { fetchData() }
            val data = deferredData.await()
            textView.text = data

            // 3. Flow example
            collectFlowData()
        }
    }

    // Suspend function simulating network call
    private suspend fun fetchData(): String {
        delay(2000)
        if ((1..10).random() > 8) throw Exception("Random failure!") // Simulate error
        return "Data Loaded Successfully!"
    }

    // Flow emitting values
    private suspend fun collectFlowData() {
        val numberFlow = flow {
            for (i in 1..5) {
                emit("Flow Item: $i")
                delay(500)
            }
        }

        numberFlow
            .flowOn(Dispatchers.IO)
            .catch { e -> textView.text = "Flow Error: ${e.message}" }
            .collect { value ->
                textView.text = value
            }
    }

    override fun onDestroy() {
        super.onDestroy()
        scope.cancel() // Cancel coroutines when Activity is destroyed
    }
}