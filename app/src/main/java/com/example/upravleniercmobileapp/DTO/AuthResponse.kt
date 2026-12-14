package com.example.upravleniercmobileapp.DTO

data class AuthResponse(
    val access_token: String,
    val token_type: String,
    val Email: String?,
    val Phone: String?,
    val Login: String?
)