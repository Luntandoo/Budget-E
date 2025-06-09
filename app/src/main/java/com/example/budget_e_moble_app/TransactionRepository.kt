package com.example.budget_e_moble_app

/**
 * A simple in-memory repository to store transactions temporarily.
 * This data will reset when the app is closed or restarted.
 */
object TransactionRepository {

    // Mutable list to hold transaction data
    val transactions = mutableListOf<Transaction>()

    /**
     * Adds a new transaction to the list.
     * @param transaction The transaction to add.
     */
    fun addTransaction(transaction: Transaction) {
        transactions.add(transaction)
    }

    /**
     * Returns the current list of transactions.
     * @return List of transactions.
     */
    fun getAllTransactions(): List<Transaction> {
        return transactions
    }

    /**
     * Clears all transactions from memory.
     */
    fun clearTransactions() {
        transactions.clear()
    }
}
