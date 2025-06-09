package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RuleDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rule_details)

        val ruleType = intent.getStringExtra("RULE_TYPE")
        val ruleTextView = findViewById<TextView>(R.id.ruleTextView)
        ruleTextView.text = "Rule: $ruleType"

        val homeButton = Button(this).apply {
            text = "Go Back Home"
            setBackgroundColor(resources.getColor(R.color.primary, null))
            setTextColor(resources.getColor(android.R.color.white, null))
            setOnClickListener {
                startActivity(Intent(this@RuleDetailsActivity, HomeActivity::class.java))
                finish()
            }
        }

        (findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.rootLayout))
            .addView(homeButton)
    }
}
