package com.example.budget_e_moble_app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ReminderAdapter(
    private var reminders: MutableList<ReminderModel>,
    private val onEditClicked: (ReminderModel) -> Unit,
    private val onDeleteClicked: (ReminderModel) -> Unit
) : RecyclerView.Adapter<ReminderAdapter.ReminderViewHolder>() {

    inner class ReminderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleText: TextView = itemView.findViewById(R.id.textTitle)
        val descText: TextView = itemView.findViewById(R.id.textDescription)
        val deadlineText: TextView = itemView.findViewById(R.id.textDeadline)
        val statusText: TextView = itemView.findViewById(R.id.textStatus)
        val editButton: Button = itemView.findViewById(R.id.btnEdit)
        val deleteButton: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReminderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_reminder, parent, false)
        return ReminderViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReminderViewHolder, position: Int) {
        val reminder = reminders[position]
        holder.titleText.text = reminder.title
        holder.descText.text = reminder.description
        holder.deadlineText.text = "Due: ${reminder.deadline}"
        holder.statusText.text = if (reminder.isPaid) "Paid" else "Unpaid"

        holder.editButton.setOnClickListener {
            onEditClicked(reminder)
        }

        holder.deleteButton.setOnClickListener {
            onDeleteClicked(reminder)
        }
    }

    override fun getItemCount(): Int = reminders.size

    fun updateData(newReminders: MutableList<ReminderModel>) {
        reminders = newReminders
        notifyDataSetChanged()
    }
}
