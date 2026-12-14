package com.example.upravleniercmobileapp.DTO

data class MoveTovarDTO(
    val Id: Int,
    val Name: String,
    val BatchNumber: String,
    val Category: String,
    val Units: String,
    val Manufacturer: String,
    val Amount: Double,
    val CellId: Int,
    val CellNumber: String
)