package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.budget_e_moble_app.databinding.ActivitySmartExpenseReminderBinding

class SmartReminderActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySmartExpenseReminderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySmartExpenseReminderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set default fragment
        replaceFragment(SetBillFragment())
        highlightTab(binding.tabSetBill)

        // Tab click listeners
        binding.tabSetBill.setOnClickListener {
            replaceFragment(SetBillFragment())
            highlightTab(binding.tabSetBill)
        }

        binding.tabReminders.setOnClickListener {
            replaceFragment(RemindersFragment())
            highlightTab(binding.tabReminders)
        }

        binding.tabPaidBills.setOnClickListener {
            replaceFragment(PaidBillsFragment())
            highlightTab(binding.tabPaidBills)
        }

        // Add bill button
        binding.addBillButton.setOnClickListener {
            startActivity(Intent(this, AddBillActivity::class.java))
        }

        // Go Back Home button
        binding.btnGoHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.reminderImage, fragment)
            .commit()
    }

    private fun highlightTab(selectedTab: TextView) {
        val allTabs = listOf(binding.tabSetBill, binding.tabReminders, binding.tabPaidBills)
        for (tab in allTabs) {
            tab.setTextColor(if (tab == selectedTab) getColor(R.color.blue_main) else getColor(R.color.grey_text))
            tab.setTypeface(null, if (tab == selectedTab) android.graphics.Typeface.BOLD else android.graphics.Typeface.NORMAL)
        }
    }
}
