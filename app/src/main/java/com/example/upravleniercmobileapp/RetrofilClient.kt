package com.example.upravleniercmobileapp
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {



    @Volatile
    var authToken: String? = null

    private val authInterceptor = { chain: Interceptor.Chain ->
        val requestBuilder = chain.request().newBuilder()
        authToken?.let { token ->
            requestBuilder.addHeader("Authorization", "Bearer $token")
        }
        chain.proceed(requestBuilder.build())
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .connectTimeout(8, TimeUnit.SECONDS)
        .readTimeout(8, TimeUnit.SECONDS)
        .build()
    private val retrofit = Retrofit.Builder()
        .baseUrl("http://10.0.2.2:5152/api/") // Базовый адрес API
        .client(client)
        .addConverterFactory(GsonConverterFactory.create()) // Автоконвертация JSON в Kotlin-объекты
        .build()
    val apiService: ApiService = retrofit.create(ApiService::class.java)
}