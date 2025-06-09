package com.example.budget_e_moble_app

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class AddBillActivity : AppCompatActivity() {

    private lateinit var inputTitle: EditText
    private lateinit var inputAmount: EditText
    private lateinit var inputDate: EditText
    private lateinit var spinnerRepeat: Spinner
    private lateinit var btnSaveBill: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_bill)

        inputTitle = findViewById(R.id.inputTitle)
        inputAmount = findViewById(R.id.inputAmount)
        inputDate = findViewById(R.id.inputDate)
        spinnerRepeat = findViewById(R.id.spinnerRepeat)
        btnSaveBill = findViewById(R.id.btnSaveBill)

        // Spinner setup
        val repeatOptions = arrayOf("None", "Daily", "Weekly", "Monthly")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, repeatOptions)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerRepeat.adapter = adapter

        // Date picker
        inputDate.setOnClickListener {
            showDatePicker()
        }

        // Save button click
        btnSaveBill.setOnClickListener {
            val title = inputTitle.text.toString().trim()
            val amount = inputAmount.text.toString().trim()
            val date = inputDate.text.toString().trim()
            val repeat = spinnerRepeat.selectedItem.toString()

            if (title.isEmpty() || amount.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newBill = Bill(
                title = title,
                amount = amount,
                date = date,
                repeat = repeat
            )

            // Add bill to shared memory (or Firebase later if needed)
            BillRepository.bills.add(newBill)

            Toast.makeText(this, "Bill Saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val datePicker = DatePickerDialog(this,
            { _, year, month, dayOfMonth ->
                val selectedDate = Calendar.getInstance()
                selectedDate.set(year, month, dayOfMonth)
                val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.US)
                inputDate.setText(sdf.format(selectedDate.time))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePicker.show()
    }
}
