package com.example.budget_e_moble_app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class MyAccountActivity : AppCompatActivity() {

    private lateinit var fullNameField: EditText
    private lateinit var emailField: EditText
    private lateinit var phoneNumberField: EditText
    private lateinit var saveButton: Button

    // Firebase
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance().reference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_account)

        // Initialize UI elements
        fullNameField = findViewById(R.id.full_name_field)
        emailField = findViewById(R.id.email_field)
        phoneNumberField = findViewById(R.id.phone_number_field)
        saveButton = findViewById(R.id.save_button)

        // Pre-fill the fields with current user data
        fullNameField.setText(UserProfile.fullName)
        emailField.setText(UserProfile.email)
        phoneNumberField.setText(UserProfile.phoneNumber)

        // Set up button click
        saveButton.setOnClickListener {
            handleSaveChanges()
        }
    }

    /**
     * Handles the "Save Changes" logic
     */
    private fun handleSaveChanges() {
        val fullName = fullNameField.text.toString().trim()
        val email = emailField.text.toString().trim()
        val phoneNumber = phoneNumberField.text.toString().trim()

        if (fullName.isEmpty()) {
            showToast("Please enter your full name.")
            return
        }

        if (email.isEmpty()) {
            showToast("Please enter your email address.")
            return
        }

        if (!isValidEmail(email)) {
            showToast("Please enter a valid email address.")
            return
        }

        if (phoneNumber.isEmpty()) {
            showToast("Please enter your phone number.")
            return
        }

        if (!isValidPhoneNumber(phoneNumber)) {
            showToast("Please enter a valid phone number.")
            return
        }

        // ✅ Save to local profile object
        UserProfile.fullName = fullName
        UserProfile.email = email
        UserProfile.phoneNumber = phoneNumber

        // ✅ Save to Firebase
        val userId = auth.currentUser?.uid
        if (userId != null) {
            val userRef = database.child("users").child(userId).child("profile")
            val profileData = mapOf(
                "fullName" to fullName,
                "email" to email,
                "phoneNumber" to phoneNumber
            )

            userRef.setValue(profileData)
                .addOnSuccessListener {
                    showToast("Profile updated successfully!")
                    finish()
                }
                .addOnFailureListener {
                    showToast("Failed to update Firebase: ${it.message}")
                }
        } else {
            showToast("User not logged in.")
        }
    }

    private fun isValidEmail(email: String): Boolean {
        val emailPattern = "[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}".toRegex()
        return email.matches(emailPattern)
    }

    private fun isValidPhoneNumber(phoneNumber: String): Boolean {
        val phonePattern = "\\d{10}".toRegex()
        return phoneNumber.matches(phonePattern)
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
