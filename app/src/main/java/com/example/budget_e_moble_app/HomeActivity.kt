package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    private lateinit var expenseButton: Button
    private lateinit var bottomNavigation: BottomNavigationView
    private lateinit var greetingText: TextView
    private lateinit var smartExpenseCard: CardView
    private lateinit var categoryGraphCard: CardView
    private lateinit var spendVsGoalCard: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Initialize UI elements
        greetingText = findViewById(R.id.greetingText)
        expenseButton = findViewById(R.id.expenseButton)
        bottomNavigation = findViewById(R.id.bottomNavigation)
        smartExpenseCard = findViewById(R.id.smartExpenseCard)
        categoryGraphCard = findViewById(R.id.categoryGraphCard)
        spendVsGoalCard = findViewById(R.id.spendVsGoalCard)

        // Update greeting with user's name
        greetingText.text = "Hi, ${UserProfile.fullName}"

        // Navigate to Add Expense screen
        expenseButton.setOnClickListener {
            startActivity(Intent(this, ExpenseActivity::class.java))
        }

        // Navigate to Smart Expense Reminder screen
        smartExpenseCard.setOnClickListener {
            startActivity(Intent(this, SmartReminderActivity::class.java))
        }

        // Navigate to Category Graph (Spending Trends)
        categoryGraphCard.setOnClickListener {
            startActivity(Intent(this, CategoryGraphActivity::class.java))
        }

        // Navigate to Spend vs Goal Graph
        spendVsGoalCard.setOnClickListener {
            startActivity(Intent(this, SpendVsGoalChartActivity::class.java))
        }

        // Bottom navigation logic
        bottomNavigation.selectedItemId = R.id.nav_overview

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_overview -> true
                R.id.nav_budget -> {
                    startActivity(Intent(this, CreateBudgetActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_savings -> {
                    startActivity(Intent(this, SavingsDashboardActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_rewards -> {
                    startActivity(Intent(this, RewardActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileSettingsActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}
