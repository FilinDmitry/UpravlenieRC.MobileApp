package com.example.upravleniercmobileapp
import com.example.upravleniercmobileapp.DTO.*
import retrofit2.Response
import retrofit2.http.*

public interface ApiService {
    @POST("mobile/auth")
    suspend fun auth(@Body request: AuthRequest): Response<AuthResponse>

    @GET("mobile/arrivals")
    suspend fun getMoveTovarArrival(): List<MoveTovarDTO>

    @GET("mobile/outbounds")
    suspend fun getMoveTovarOutbound(): List<MoveTovarDTO>

    @PATCH("mobile/MoveToSklad/{id}")
    suspend fun moveToSklad(@Path("id") id: Int): Response<Unit>

    @PATCH("mobile/MoveFromSklad/{id}")
    suspend fun moveFromSklad(@Path("id") id: Int): Response<Unit>
}