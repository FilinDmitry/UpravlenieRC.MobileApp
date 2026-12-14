package com.example.upravleniercmobileapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.upravleniercmobileapp.DTO.AuthRequest
import androidx.lifecycle.lifecycleScope
import com.example.upravleniercmobileapp.RetrofitClient
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch
import android.content.Intent

class MainActivity : AppCompatActivity() {
    private lateinit var btn : Button
    private lateinit var Tb_login : EditText
    private lateinit var Tb_password : EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        btn = findViewById<Button>(R.id.btn_auth)
        Tb_password = findViewById<EditText>(R.id.editText_password)
        Tb_login = findViewById<EditText>(R.id.editText_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    public fun auth_click (view: View)
    {
        val login = Tb_login.text?.toString()?.trim().orEmpty()
        val password = Tb_password.text?.toString().orEmpty()
        if (login.isNullOrEmpty()) {
            Toast.makeText(this, "введите логин", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isNullOrEmpty()) {
            Toast.makeText(this, "введите пароль", Toast.LENGTH_SHORT).show()
            return
        }
        login(login, password)

    }


    fun login(login: String, password: String) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.auth(AuthRequest(login, password))

                when (response.code()) {
                    200 -> {
                        val body = response.body()!!
                        RetrofitClient.authToken = body.access_token
                        startActivity(Intent(this@MainActivity, ListTovarActivity::class.java))
                        finish()
                    }
                    401 -> {
                        val message = response.errorBody()?.string()
                        Toast.makeText(this@MainActivity, message ?: "Неверный логин или пароль", Toast.LENGTH_SHORT).show()

                    }
                    else -> Toast.makeText(this@MainActivity, "Ошибка сервера", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Ошибка подключения к серверу", Toast.LENGTH_SHORT).show()
            }
        }
    }
}