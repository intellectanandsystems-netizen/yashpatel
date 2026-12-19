package com.example.college

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val remember = findViewById<CheckBox>(R.id.cbRemember)
        val login = findViewById<Button>(R.id.btnLogin)
        val register = findViewById<TextView>(R.id.tvRegister)
        val forgot = findViewById<TextView>(R.id.tvForgot)

        login.setOnClickListener {

            val userEmail = email.text.toString().trim()
            val userPassword = password.text.toString().trim()

            if (userEmail.isEmpty()) {
                email.error = "Enter Student Email / ID"
            }
            else if (userPassword.isEmpty()) {
                password.error = "Enter Password"
            }
            else {
                Toast.makeText(
                    this,
                    "Login Successful",
                    Toast.LENGTH_SHORT
                ).show()

                // Dashboard navigation will be added
                // after creating DashboardActivity
            }
        }

        register.setOnClickListener {
            Toast.makeText(
                this,
                "Registration screen coming soon",
                Toast.LENGTH_SHORT
            ).show()
        }

        forgot.setOnClickListener {
            Toast.makeText(
                this,
                "Forgot Password clicked",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}