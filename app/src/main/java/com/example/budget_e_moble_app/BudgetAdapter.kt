package com.example.budget_e_moble_app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class BudgetAdapter(private val budgets: List<Budget>) : RecyclerView.Adapter<BudgetAdapter.BudgetViewHolder>() {

    class BudgetViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val typeText: TextView = itemView.findViewById(R.id.textType)
        val dateRangeText: TextView = itemView.findViewById(R.id.textDateRange)
        val amountText: TextView = itemView.findViewById(R.id.textAmount)
        val categoryText: TextView = itemView.findViewById(R.id.textCategory)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BudgetViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_budget_history, parent, false)
        return BudgetViewHolder(view)
    }

    override fun onBindViewHolder(holder: BudgetViewHolder, position: Int) {
        val budget = budgets[position]
        holder.typeText.text = "Type: ${budget.type}"
        holder.dateRangeText.text = "From ${budget.startDate} to ${budget.endDate}"
        holder.amountText.text = "Amount: R${budget.amount}"
        holder.categoryText.text = "Category: ${budget.category}"
    }

    override fun getItemCount(): Int = budgets.size
}
