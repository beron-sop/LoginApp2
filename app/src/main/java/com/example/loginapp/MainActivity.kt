package com.example.loginapp

import android.os.Bundle
import android.view.View
import android.view.animation.AlphaAnimation
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

@Suppress("DEPRECATION")
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        window.statusBarColor = android.graphics.Color.WHITE

        // Reference views
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)
        val formLayout = findViewById<LinearLayout>(R.id.formLayout)

        // Hardcoded credentials
        val validUsername = "admin"
        val validPassword = "admin123"

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                tvMessage.text = "Please fill in both fields."
                tvMessage.setTextColor(resources.getColor(android.R.color.holo_red_dark))
                tvMessage.visibility = View.VISIBLE
            } else if (username == validUsername && password == validPassword) {
                // Hide the form
                formLayout.visibility = View.GONE

                // Fade-in animation for welcome message
                val fadeIn = AlphaAnimation(0f, 1f)
                fadeIn.duration = 800 // 0.8 seconds

                // Show welcome message in the middle
                tvMessage.text = "Welcome, $username!"
                tvMessage.setTextColor(resources.getColor(android.R.color.holo_green_dark))
                tvMessage.visibility = View.VISIBLE
                tvMessage.startAnimation(fadeIn)

            } else {
                tvMessage.text = "Invalid username or password. Try again."
                tvMessage.setTextColor(resources.getColor(android.R.color.holo_red_dark))
                tvMessage.visibility = View.VISIBLE
                etPassword.text.clear()
            }
        }
    }
}
