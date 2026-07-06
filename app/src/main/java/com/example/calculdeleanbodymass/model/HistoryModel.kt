package com.example.calculdeleanbodymass.model
data class HistoryModel(
    val id: Int,
    val date: String,
    val weight: Double,
    val height: Double,
    val gender: String,
    val lbm: Double,
    val status: String
)