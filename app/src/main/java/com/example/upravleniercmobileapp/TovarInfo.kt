package com.example.upravleniercmobileapp

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class TovarInfo : AppCompatActivity() {
    private var tovarId = 0
    private var isArrival = true
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tovar_info)
        tovarId = intent.getIntExtra("id", 0)
        isArrival = intent.getBooleanExtra("isArrival", true)
        findViewById<TextView>(R.id.Name).text = intent.getStringExtra("name")
        findViewById<TextView>(R.id.Category).text = "Категория: ${intent.getStringExtra("category")}"
        findViewById<TextView>(R.id.Manufacturer).text = "Производитель: ${intent.getStringExtra("manufacturer")}"
        findViewById<TextView>(R.id.Batch).text = "Партия: ${intent.getStringExtra("batchNumber")}"
        findViewById<TextView>(R.id.Amount).text ="Количество: ${intent.getDoubleExtra("amount", 0.0)} ${intent.getStringExtra("units")}"
        findViewById<TextView>(R.id.Cell).text = "Ячейка: ${intent.getStringExtra("cellNumber")}"
    }
    public fun GoBackClick(view: View)
    {
        setResult(RESULT_CANCELED)
        finish()
    }
    public fun Click(view: View)
    {
        lifecycleScope.launch {
            try {
                val response = if (isArrival) {
                    RetrofitClient.apiService.moveToSklad(tovarId)
                } else {
                    RetrofitClient.apiService.moveFromSklad(tovarId)
                }

                if (response.isSuccessful) {
                    Toast.makeText(this@TovarInfo, "Успешно пермещено", Toast.LENGTH_SHORT).show()
                    setResult(RESULT_OK)
                    finish()
                } else {
                    val message = response.errorBody()?.string()
                    when (response.code()) {
                        400 -> Toast.makeText(this@TovarInfo, message ?: "Ошибка запроса", Toast.LENGTH_SHORT).show()
                        404 -> Toast.makeText(this@TovarInfo, message ?: "Запись не найдена", Toast.LENGTH_SHORT).show()
                        409 -> Toast.makeText(this@TovarInfo, message ?: "Перемещение уже выполнено", Toast.LENGTH_SHORT).show()
                        else -> Toast.makeText(this@TovarInfo, "Ошибка сервера: ${response.code()}", Toast.LENGTH_SHORT).show()
                    }
                }

            } catch (e: Exception) {
                Toast.makeText(this@TovarInfo, "Ошибка подключения к серверу", Toast.LENGTH_SHORT).show()
            }
        }
    }
}