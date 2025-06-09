package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TransactionHistoryActivity : AppCompatActivity() {

    private lateinit var transactionRecyclerView: RecyclerView
    private lateinit var transactionAdapter: TransactionAdapter
    private lateinit var dateFilterSpinner: Spinner
    private lateinit var categoryFilterSpinner: Spinner
    private lateinit var categoryTotalsText: TextView
    private lateinit var searchInput: EditText
    private lateinit var viewGraphButton: Button
    private lateinit var viewSpendVsGoalButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transaction_history)

        // Bind UI
        transactionRecyclerView = findViewById(R.id.transactionRecyclerView)
        dateFilterSpinner = findViewById(R.id.dateFilterSpinner)
        categoryFilterSpinner = findViewById(R.id.categoryFilterSpinner)
        categoryTotalsText = findViewById(R.id.categoryTotalsText)
        searchInput = findViewById(R.id.searchInput)
        viewGraphButton = findViewById(R.id.viewGraphButton)
        viewSpendVsGoalButton = findViewById(R.id.viewSpendVsGoalButton)

        // RecyclerView setup
        transactionRecyclerView.layoutManager = LinearLayoutManager(this)
        transactionAdapter = TransactionAdapter(TransactionRepository.transactions)
        transactionRecyclerView.adapter = transactionAdapter

        // Filter options
        val dateFilters = listOf("All Time", "Last 7 Days", "This Month")
        dateFilterSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, dateFilters)

        val categories = listOf("All Categories") + TransactionRepository.transactions.map { it.category }.distinct()
        categoryFilterSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)

        // Unified filter handler
        val applyFilters = {
            val date = dateFilterSpinner.selectedItem?.toString() ?: "All Time"
            val category = categoryFilterSpinner.selectedItem?.toString() ?: "All Categories"
            val query = searchInput.text.toString()
            val filtered = filterTransactions(date, category, query)
            transactionAdapter.updateData(filtered)
            updateCategoryTotals(filtered)
        }

        dateFilterSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) = applyFilters()
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        categoryFilterSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) = applyFilters()
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        searchInput.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = applyFilters()
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        viewGraphButton.setOnClickListener {
            startActivity(Intent(this, CategoryGraphActivity::class.java))
        }

        viewSpendVsGoalButton.setOnClickListener {
            startActivity(Intent(this, SpendVsGoalChartActivity::class.java))
        }

        // Initial load
        applyFilters()
    }

    override fun onResume() {
        super.onResume()
        val date = dateFilterSpinner.selectedItem?.toString() ?: "All Time"
        val category = categoryFilterSpinner.selectedItem?.toString() ?: "All Categories"
        val query = searchInput.text.toString()
        val filtered = filterTransactions(date, category, query)
        transactionAdapter.updateData(filtered)
        updateCategoryTotals(filtered)
    }

    private fun filterTransactions(dateFilter: String, categoryFilter: String, query: String = ""): List<Transaction> {
        val now = System.currentTimeMillis()
        val millisInDay = 86_400_000L

        return TransactionRepository.transactions.filter { transaction ->
            val matchDate = when (dateFilter) {
                "Last 7 Days" -> now - transaction.timestamp <= 7 * millisInDay
                "This Month" -> {
                    val calendar = java.util.Calendar.getInstance().apply {
                        set(java.util.Calendar.DAY_OF_MONTH, 1)
                        set(java.util.Calendar.HOUR_OF_DAY, 0)
                        set(java.util.Calendar.MINUTE, 0)
                        set(java.util.Calendar.SECOND, 0)
                        set(java.util.Calendar.MILLISECOND, 0)
                    }
                    transaction.timestamp >= calendar.timeInMillis
                }
                else -> true
            }

            val matchCategory = categoryFilter == "All Categories" || transaction.category == categoryFilter
            val matchQuery = query.isBlank() || transaction.title.contains(query, true) || transaction.subtitle.contains(query, true)

            matchDate && matchCategory && matchQuery
        }
    }

    private fun updateCategoryTotals(transactions: List<Transaction>) {
        val grouped = transactions.groupBy { it.category }
            .mapValues { entry -> entry.value.sumOf { it.amount } }

        categoryTotalsText.text = if (grouped.isEmpty()) {
            "No transactions"
        } else {
            grouped.entries.joinToString(" | ") {
                "${it.key}: R${"%.2f".format(it.value)}"
            }
        }
    }
}
