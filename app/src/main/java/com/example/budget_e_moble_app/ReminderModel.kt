package com.example.budget_e_moble_app

data class ReminderModel(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val deadline: String = "", // in format yyyy-MM-dd
    val isPaid: Boolean = false
)