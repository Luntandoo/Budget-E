package com.example.budget_e_moble_app

import java.util.UUID

data class Bill(
    val id: String = UUID.randomUUID().toString(),
    var title: String,
    var amount: String,
    var date: String,
    var isPaid: Boolean = false,
    val repeat: String
)
