package com.example.budget_e_moble_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class ResetPasswordActivity : AppCompatActivity() {

    // Declare UI elements
    private lateinit var newPasswordField: EditText
    private lateinit var confirmPasswordField: EditText
    private lateinit var resetPasswordButton: Button

    // Firebase Auth instance
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reset_password)

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Initialize UI elements
        newPasswordField = findViewById(R.id.new_password_field)
        confirmPasswordField = findViewById(R.id.confirm_password_field)
        resetPasswordButton = findViewById(R.id.reset_password_button)

        // Handle reset button click
        resetPasswordButton.setOnClickListener {
            handleResetPassword()
        }
    }

    /**
     * Handles the logic when the "Reset Password" button is clicked.
     */
    private fun handleResetPassword() {
        val newPassword = newPasswordField.text.toString().trim()
        val confirmPassword = confirmPasswordField.text.toString().trim()

        // Validation
        if (newPassword.isEmpty()) {
            showToast("Please enter your new password.")
            return
        }

        if (newPassword.length < 6) {
            showToast("Password must be at least 6 characters long.")
            return
        }

        if (confirmPassword.isEmpty()) {
            showToast("Please confirm your new password.")
            return
        }

        if (newPassword != confirmPassword) {
            showToast("Passwords do not match.")
            return
        }

        // 🔐 Firebase password update
        val user = auth.currentUser
        if (user != null) {
            user.updatePassword(newPassword)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        showToast("Password reset successfully.")
                        navigateToLoginScreen()
                    } else {
                        showToast("Failed to reset password: ${task.exception?.message}")
                    }
                }
        } else {
            showToast("No user is logged in.")
        }
    }

    /**
     * Navigates to the Login screen.
     */
    private fun navigateToLoginScreen() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }

    /**
     * Displays a Toast message.
     */
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
