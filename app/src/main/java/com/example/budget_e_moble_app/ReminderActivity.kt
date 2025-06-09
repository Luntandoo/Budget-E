package com.example.budget_e_moble_app

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ReminderActivity : AppCompatActivity() {

    private lateinit var recyclerReminders: RecyclerView
    private lateinit var emptyStateText: TextView
    private lateinit var reminderAdapter: ReminderAdapter
    private val reminderList = mutableListOf<ReminderModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reminders)

        recyclerReminders = findViewById(R.id.recyclerReminders)
        emptyStateText = findViewById(R.id.emptyStateText)

        recyclerReminders.layoutManager = LinearLayoutManager(this)

        reminderAdapter = ReminderAdapter(
            reminderList,
            onEditClicked = { reminder ->
                Toast.makeText(this, "Edit ${reminder.title}", Toast.LENGTH_SHORT).show()
                // TODO: Launch edit screen or dialog
            },
            onDeleteClicked = { reminder ->
                reminderList.remove(reminder)
                reminderAdapter.updateData(reminderList)
                checkEmptyState()
                Toast.makeText(this, "${reminder.title} deleted", Toast.LENGTH_SHORT).show()
            }
        )

        recyclerReminders.adapter = reminderAdapter
        loadReminders()
    }

    private fun loadReminders() {
        reminderList.clear()
        reminderList.addAll(
            listOf(
                ReminderModel("1", "Pay Rent", "Due by month end", "2025-06-30"),
                ReminderModel("2", "WiFi Bill", "Due on the 5th", "2025-06-05", true)
            )
        )
        reminderAdapter.updateData(reminderList)
        checkEmptyState()
    }

    private fun checkEmptyState() {
        if (reminderList.isEmpty()) {
            emptyStateText.visibility = View.VISIBLE
            recyclerReminders.visibility = View.GONE
        } else {
            emptyStateText.visibility = View.GONE
            recyclerReminders.visibility = View.VISIBLE
        }
    }
}
