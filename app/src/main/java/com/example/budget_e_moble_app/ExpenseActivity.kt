package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ExpenseActivity : AppCompatActivity() {

    private lateinit var nameInput: EditText
    private lateinit var amountInput: EditText
    private lateinit var dateInput: EditText
    private lateinit var invoiceEditText: EditText
    private lateinit var categorySpinner: Spinner
    private lateinit var addExpenseButton: Button
    private lateinit var historyText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        nameInput = findViewById(R.id.nameInput)
        amountInput = findViewById(R.id.amountInput)
        dateInput = findViewById(R.id.dateInput)
        invoiceEditText = findViewById(R.id.invoiceEditText)
        categorySpinner = findViewById(R.id.categorySpinner)
        addExpenseButton = findViewById(R.id.addExpenseButton)
        historyText = findViewById(R.id.textHistory)

        val categories = listOf("Food", "Transport", "Entertainment", "Utilities", "Other")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = adapter

        addExpenseButton.setOnClickListener {
            handleAddExpense()
        }

        historyText.setOnClickListener {
            startActivity(Intent(this, TransactionHistoryActivity::class.java))
        }
    }

    private fun handleAddExpense() {
        val name = nameInput.text.toString().trim()
        val amount = amountInput.text.toString().trim()
        val date = dateInput.text.toString().trim()
        val invoice = invoiceEditText.text.toString().trim()
        val category = categorySpinner.selectedItem.toString()

        if (name.isEmpty() || amount.isEmpty() || date.isEmpty()) {
            showToast("Please fill in all required fields.")
            return
        }

        val amountValue = amount.toDoubleOrNull()
        if (amountValue == null || amountValue <= 0) {
            showToast("Invalid amount.")
            return
        }

        val transaction = Transaction(
            title = "$category - $name",
            subtitle = date,
            amount = amountValue,
            category = category,
            timestamp = System.currentTimeMillis()
        )

        TransactionRepository.addTransaction(transaction)
        showToast("Expense added successfully!")
        clearInputFields()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    private fun clearInputFields() {
        nameInput.text.clear()
        amountInput.text.clear()
        dateInput.text.clear()
        invoiceEditText.text.clear()
        categorySpinner.setSelection(0)
    }
}
