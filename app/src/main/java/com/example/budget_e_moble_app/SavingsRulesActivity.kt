package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SavingsRulesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_savings_rules)

        findViewById<Button>(R.id.spendLessRuleButton).setOnClickListener { openRuleInput("Spend Less Rule") }
        findViewById<Button>(R.id.twoWeekRuleButton).setOnClickListener { openRuleInput("Two Week Rule") }
        findViewById<Button>(R.id.guiltyPleasureRuleButton).setOnClickListener { openRuleInput("Guilty Pleasure Rule") }
        findViewById<Button>(R.id.ifNotThisThenThatButton).setOnClickListener { openRuleInput("If Not This Then That Rule") }

        findViewById<Button>(R.id.buyCarButton).setOnClickListener { openRuleInput("Buy Car") }
        findViewById<Button>(R.id.buyIphoneButton).setOnClickListener { openRuleInput("Buy iPhone") }
        findViewById<Button>(R.id.vacationButton).setOnClickListener { openRuleInput("Vacation") }
        findViewById<Button>(R.id.housingButton).setOnClickListener { openRuleInput("Housing") }
    }

    private fun openRuleInput(ruleType: String) {
        val intent = Intent(this, CreateRuleActivity::class.java)
        intent.putExtra("RULE_TYPE", ruleType)
        startActivity(intent)
    }
}
