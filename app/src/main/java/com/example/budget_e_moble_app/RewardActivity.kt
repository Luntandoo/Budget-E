package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RewardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reward)

        val ticTacToeButton = findViewById<Button>(R.id.btnGames)
        val seeAllGamesText = findViewById<TextView>(R.id.seeAllText)
        val goHomeButton = findViewById<Button>(R.id.btnGoHome)

        // Ensure all are clickable
        ticTacToeButton.isEnabled = true
        seeAllGamesText.isEnabled = true

        ticTacToeButton.setOnClickListener {
            val intent = Intent(this, TicTacToeStartActivity::class.java)
            startActivity(intent)
        }

        goHomeButton.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }
}
