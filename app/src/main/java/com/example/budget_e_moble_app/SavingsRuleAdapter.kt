package com.example.budget_e_moble_app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SavingsRuleAdapter(private val rules: List<SavingsRule>) :
    RecyclerView.Adapter<SavingsRuleAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ruleType: TextView = itemView.findViewById(R.id.ruleTypeText)
        val amount: TextView = itemView.findViewById(R.id.amountText)
        val location: TextView = itemView.findViewById(R.id.locationText)
        val duration: TextView = itemView.findViewById(R.id.durationText)
        val goal: TextView = itemView.findViewById(R.id.goalText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_savings_rule, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = rules.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val rule = rules[position]
        holder.ruleType.text = rule.ruleType
        holder.amount.text = "Limit: R${rule.amount}"
        holder.location.text = "At: ${rule.location}"
        holder.duration.text = "Duration: ${rule.duration}"
        holder.goal.text = "Goal: ${rule.goal}"
    }
}
