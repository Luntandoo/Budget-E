package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class ForgotPasswordActivity : AppCompatActivity() {

    // UI Elements
    private lateinit var emailField: EditText
    private lateinit var sendInstructionsButton: Button

    // Firebase Auth
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        // Initialize Firebase
        auth = FirebaseAuth.getInstance()

        // Initialize views
        emailField = findViewById(R.id.email_field)
        sendInstructionsButton = findViewById(R.id.send_instructions_button)

        // Handle button click
        sendInstructionsButton.setOnClickListener {
            handleSendInstructions()
        }
    }

    /**
     * Validates and sends a Firebase password reset email.
     */
    private fun handleSendInstructions() {
        val email = emailField.text.toString().trim()

        if (email.isEmpty()) {
            showToast("Please enter your email address.")
            return
        }

        if (!isValidEmail(email)) {
            showToast("Please enter a valid email address.")
            return
        }

        // 🔌 Firebase Password Reset Email
        auth.sendPasswordResetEmail(email)
            .addOnSuccessListener {
                showToast("Password reset instructions sent to $email.")
                navigateToConfirmationScreen(email)
            }
            .addOnFailureListener { error ->
                showToast("❌ Failed to send reset email: ${error.message}")
            }
    }

    /**
     * Regex-based email validator.
     */
    private fun isValidEmail(email: String): Boolean {
        val emailPattern = "[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}".toRegex()
        return email.matches(emailPattern)
    }

    /**
     * Navigate to the confirmation screen after successful email dispatch.
     */
    private fun navigateToConfirmationScreen(email: String) {
        val intent = Intent(this, ConfirmationActivity::class.java)
        intent.putExtra("EMAIL", email)
        startActivity(intent)
        finish()
    }

    /**
     * Utility to show a toast message.
     */
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
