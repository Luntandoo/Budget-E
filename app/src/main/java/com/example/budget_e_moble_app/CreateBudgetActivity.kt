package com.example.budget_e_moble_app

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import java.text.SimpleDateFormat
import java.util.*

class CreateBudgetActivity : AppCompatActivity() {

    private lateinit var spinnerBudgetType: Spinner
    private lateinit var startDateInput: EditText
    private lateinit var endDateInput: EditText
    private lateinit var amountInput: EditText
    private lateinit var spinnerCategory: Spinner
    private lateinit var buttonCreateBudget: Button

    private val calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_budget)

        spinnerBudgetType = findViewById(R.id.spinnerBudgetType)
        startDateInput = findViewById(R.id.startDateInput)
        endDateInput = findViewById(R.id.endDateInput)
        amountInput = findViewById(R.id.amountInput)
        spinnerCategory = findViewById(R.id.spinnerCategory)
        buttonCreateBudget = findViewById(R.id.buttonCreateBudget)

        setupSpinners()
        setupDatePicker(startDateInput)
        setupDatePicker(endDateInput)

        buttonCreateBudget.setOnClickListener {
            createBudget()
        }

        findViewById<Button>(R.id.buttonGoHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        findViewById<Button>(R.id.buttonViewBudgetHistory).setOnClickListener {
            startActivity(Intent(this, BudgetHistoryActivity::class.java))
        }
    }

    private fun setupSpinners() {
        val types = listOf("Monthly", "Weekly", "Yearly")
        val categories = listOf("Food", "Transport", "Entertainment", "Other")

        spinnerBudgetType.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, types).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        spinnerCategory.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
    }

    private fun setupDatePicker(editText: EditText) {
        editText.setOnClickListener {
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val dialog = DatePickerDialog(this, { _, y, m, d ->
                calendar.set(y, m, d)
                val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                editText.setText(sdf.format(calendar.time))
            }, year, month, day)

            dialog.show()
        }
    }

    private fun createBudget() {
        val type = spinnerBudgetType.selectedItem.toString()
        val start = startDateInput.text.toString()
        val end = endDateInput.text.toString()
        val amountText = amountInput.text.toString()
        val category = spinnerCategory.selectedItem.toString()

        if (start.isEmpty() || end.isEmpty() || amountText.isEmpty()) {
            Toast.makeText(this, "All fields required", Toast.LENGTH_SHORT).show()
            return
        }

        val amount = amountText.toDoubleOrNull()
        if (amount == null || amount <= 0) {
            Toast.makeText(this, "Invalid amount", Toast.LENGTH_SHORT).show()
            return
        }

        val budget = Budget(type, start, end, amount, category)

        // ✅ Save to local repository
        BudgetRepository.addBudget(budget)

        // ✅ Firebase Realtime Database saving logic
        val dbRef = FirebaseDatabase.getInstance().reference
        val budgetId = dbRef.child("budgets").push().key
        if (budgetId != null) {
            dbRef.child("budgets").child(budgetId).setValue(budget)
                .addOnSuccessListener {
                    Toast.makeText(this, "✅ Budget saved!", Toast.LENGTH_SHORT).show()
                    clearFields()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "❌ Failed to save: ${it.message}", Toast.LENGTH_LONG).show()
                }
        } else {
            Toast.makeText(this, "❌ Failed to generate budget ID", Toast.LENGTH_LONG).show()
        }
    }

    private fun clearFields() {
        spinnerBudgetType.setSelection(0)
        spinnerCategory.setSelection(0)
        startDateInput.text.clear()
        endDateInput.text.clear()
        amountInput.text.clear()
    }
}
