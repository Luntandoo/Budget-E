package com.example.budget_e_moble_app

object BudgetRepository {
    private val budgets = mutableListOf<Budget>()

    fun addBudget(budget: Budget) {
        budgets.add(budget)
    }

    fun getBudgets(): List<Budget> {
        return budgets
    }
}
