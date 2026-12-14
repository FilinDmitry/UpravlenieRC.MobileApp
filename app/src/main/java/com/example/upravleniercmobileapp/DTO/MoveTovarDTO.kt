package com.example.upravleniercmobileapp.DTO

data class MoveTovarDTO(
    val id: Int,
    val name: String,
    val batchNumber: String,
    val category: String,
    val units: String,
    val manufacturer: String,
    val amount: Double,
    val cellId: Int,
    val cellNumber: String
)