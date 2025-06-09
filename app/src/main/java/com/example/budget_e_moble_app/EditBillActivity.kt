package com.example.budget_e_moble_app

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.find
import kotlin.run
import kotlin.text.isEmpty
import kotlin.text.toDoubleOrNull
import kotlin.text.trim

class EditBillActivity : AppCompatActivity() {

    private lateinit var titleInput: EditText
    private lateinit var amountInput: EditText
    private lateinit var dateInput: EditText
    private lateinit var btnSave: Button

    private var currentBill: Bill? = null
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_bill)

        titleInput = findViewById(R.id.editTitle)
        amountInput = findViewById(R.id.editAmount)
        dateInput = findViewById(R.id.editDate)
        btnSave = findViewById(R.id.btnSaveEdit)

        val billId = intent.getStringExtra("bill_id")

        // Get the bill from repository
        currentBill = BillRepository.getAllBills().find { it.id == billId }

        if (currentBill == null) {
            Toast.makeText(this, "Bill not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Populate existing values
        titleInput.setText(currentBill!!.title)
        amountInput.setText(currentBill!!.amount.toString())
        dateInput.setText(currentBill!!.date)

        // Date picker dialog
        dateInput.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(this, { _, year, month, dayOfMonth ->
                val selectedDate = Calendar.getInstance()
                selectedDate.set(year, month, dayOfMonth)
                dateInput.setText(dateFormat.format(selectedDate.time))
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show()
        }

        btnSave.setOnClickListener {
            val updatedTitle = titleInput.text.toString().trim()
            val updatedAmount = amountInput.text.toString().toDoubleOrNull()
            val updatedDate = dateInput.text.toString().trim()

            if (updatedTitle.isEmpty() || updatedAmount == null || updatedDate.isEmpty()) {
                Toast.makeText(this, "Please fill all fields correctly", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val updatedBill = currentBill!!.copy(
                title = updatedTitle,
                amount = updatedAmount.run { Double.toString() },
                date = updatedDate
            )

            BillRepository.updateBill(updatedBill)
            Toast.makeText(this, "Bill updated", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
