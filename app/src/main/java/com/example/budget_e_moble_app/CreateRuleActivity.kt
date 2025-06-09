package com.example.budget_e_moble_app

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import java.text.SimpleDateFormat
import java.util.*

class CreateRuleActivity : AppCompatActivity() {

    private lateinit var spendLessThanInput: EditText
    private lateinit var locationInput: EditText
    private lateinit var durationInput: EditText
    private lateinit var longTermGoalInput: EditText
    private lateinit var ruleCategoryText: TextView
    private lateinit var buttonCreateRule: Button
    private lateinit var buttonViewRuleHistory: Button

    private var selectedRuleType: String? = null
    private val calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_rule)

        selectedRuleType = intent.getStringExtra("RULE_TYPE")

        ruleCategoryText = findViewById(R.id.ruleCategory)
        ruleCategoryText.text = selectedRuleType ?: "Custom Rule"

        spendLessThanInput = findViewById(R.id.spendLessThanInput)
        locationInput = findViewById(R.id.locationInput)
        durationInput = findViewById(R.id.durationInput)
        longTermGoalInput = findViewById(R.id.longTermGoalInput)
        buttonCreateRule = findViewById(R.id.buttonCreateRule)
        buttonViewRuleHistory = findViewById(R.id.buttonViewRuleHistory)

        buttonCreateRule.setOnClickListener {
            handleCreateRule()
        }

        buttonViewRuleHistory.setOnClickListener {
            val intent = Intent(this, SavingsRuleHistoryActivity::class.java)
            startActivity(intent)
        }

        setupDatePicker(durationInput)
    }

    private fun handleCreateRule() {
        val amountStr = spendLessThanInput.text.toString().trim()
        val location = locationInput.text.toString().trim()
        val duration = durationInput.text.toString().trim()
        val goal = longTermGoalInput.text.toString().trim()

        if (amountStr.isEmpty() || location.isEmpty() || duration.isEmpty() || goal.isEmpty()) {
            showToast("Please fill all fields.")
            return
        }

        val amount = amountStr.toDoubleOrNull()
        if (amount == null || amount <= 0) {
            showToast("Enter a valid amount.")
            return
        }

        val rule = SavingsRule(
            ruleType = selectedRuleType ?: "Custom Rule",
            amount = amount,
            location = location,
            duration = duration,
            goal = goal
        )

        // ✅ Save locally
        SavingsRuleRepository.addRule(rule)

        // ✅ Save to Firebase
        val dbRef = FirebaseDatabase.getInstance().reference
        val ruleId = dbRef.child("savingsRules").push().key
        if (ruleId != null) {
            dbRef.child("savingsRules").child(ruleId).setValue(rule)
                .addOnSuccessListener {
                    showToast("Rule saved successfully.")
                    clearInputFields()
                }
                .addOnFailureListener {
                    showToast("Failed to save to Firebase.")
                }
        } else {
            showToast("Failed to generate ID.")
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

    private fun clearInputFields() {
        spendLessThanInput.text.clear()
        locationInput.text.clear()
        durationInput.text.clear()
        longTermGoalInput.text.clear()
    }

    private fun showToast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
