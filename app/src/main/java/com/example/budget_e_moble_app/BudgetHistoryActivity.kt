package com.example.budget_e_moble_app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BudgetHistoryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: BudgetAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_budget_history)

        recyclerView = findViewById(R.id.recyclerViewBudgetHistory)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val budgetList = BudgetRepository.getBudgets()
        adapter = BudgetAdapter(budgetList)
        recyclerView.adapter = adapter
    }
}
