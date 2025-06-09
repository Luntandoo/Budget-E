package com.example.budget_e_moble_app

import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class GoalProgressActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var progressStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_goal_progress)

        progressBar = findViewById(R.id.progressBar)
        progressStatus = findViewById(R.id.progressStatus)

        // Sample data - Replace with actual logic
        val totalSpent = 200.0
        val minGoal = 500.0
        val maxGoal = 1000.0

        // Progress as percent of max goal
        val percent = ((totalSpent / maxGoal) * 100).toInt()
        progressBar.progress = percent

        progressStatus.text = "R$totalSpent spent (Goal: R$minGoal - R$maxGoal)"
    }
}
