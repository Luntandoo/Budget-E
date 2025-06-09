package com.example.budget_e_moble_app

data class Transaction(
    val title: String,
    val subtitle: String,
    val amount: Double,
    val category: String,
    val timestamp: Long
)
