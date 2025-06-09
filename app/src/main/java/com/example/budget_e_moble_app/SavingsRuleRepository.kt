package com.example.budget_e_moble_app

// This is an example, your actual repository might be different
object SavingsRuleRepository {
    private val rules = mutableListOf<SavingsRule>()

    fun addRule(rule: SavingsRule) { // Expects a SavingsRule object
        rules.add(rule)
        // You might want to persist this list to a database or SharedPreferences
        println("Rule added: $rule")
        println("All rules: $rules")
    }

    fun getRules(): List<SavingsRule> {
        return rules.toList()
    }
}