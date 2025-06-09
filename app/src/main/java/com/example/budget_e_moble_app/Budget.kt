package com.example.budget_e_moble_app

data class Budget(
    val type: String,
    val startDate: String,
    val endDate: String,
    val amount: Double,
    val category: String
)
