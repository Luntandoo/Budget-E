package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class ProfileSettingsActivity : AppCompatActivity() {

    private lateinit var buttonMyAccount: Button
    private lateinit var buttonHelpCenter: Button
    private lateinit var buttonSettings: Button
    private lateinit var userNameTextView: TextView

    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance().reference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_settings)

        // Initialize UI elements
        userNameTextView = findViewById(R.id.userName)
        buttonMyAccount = findViewById(R.id.buttonMyAccount)
        buttonHelpCenter = findViewById(R.id.buttonHelpCenter)
        buttonSettings = findViewById(R.id.buttonSettings)

        // 🔁 Try load from Firebase first, fallback to local UserProfile
        fetchUserProfile()

        // Set up button listeners
        buttonMyAccount.setOnClickListener {
            navigateToMyAccount()
        }

        buttonHelpCenter.setOnClickListener {
            navigateToHelpCenter()
        }

        buttonSettings.setOnClickListener {
            navigateToSettings()
        }
    }

    /**
     * Load user's full name from Firebase or fallback to cached UserProfile
     */
    private fun fetchUserProfile() {
        val uid = auth.currentUser?.uid
        if (uid != null) {
            val profileRef = database.child("users").child(uid).child("profile")
            profileRef.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val fullName = snapshot.child("fullName").getValue(String::class.java)
                    if (!fullName.isNullOrEmpty()) {
                        userNameTextView.text = fullName
                        UserProfile.fullName = fullName
                    } else {
                        userNameTextView.text = UserProfile.fullName
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    userNameTextView.text = UserProfile.fullName
                }
            })
        } else {
            userNameTextView.text = UserProfile.fullName
        }
    }

    private fun navigateToMyAccount() {
        startActivity(Intent(this, MyAccountActivity::class.java))
    }

    private fun navigateToHelpCenter() {
        startActivity(Intent(this, HelpCenterActivity::class.java))
    }

    private fun navigateToSettings() {
        startActivity(Intent(this, SettingsActivity::class.java))
    }
}
