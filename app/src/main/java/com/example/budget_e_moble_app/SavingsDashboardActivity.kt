package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SavingsDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_savings_dashboard)

        val goBackButton = findViewById<Button>(R.id.buttonGoBackHome)
        goBackButton.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        val createNowLink = findViewById<TextView>(R.id.createNowLink)
        createNowLink.setOnClickListener {
            startActivity(Intent(this, SavingsRulesActivity::class.java))
        }

        val viewHistoryButton = findViewById<Button>(R.id.buttonViewRuleHistory)
        viewHistoryButton.setOnClickListener {
            startActivity(Intent(this, SavingsRuleHistoryActivity::class.java))
        }
    }
}
