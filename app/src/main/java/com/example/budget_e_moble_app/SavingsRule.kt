package com.example.budget_e_moble_app

data class SavingsRule(
    val ruleType: String,
    val amount: Double,
    val location: String,
    val duration: String,
    val goal: String
    // Add any other relevant properties, like an ID
    // val id: String = UUID.randomUUID().toString() // Example for a unique ID
)