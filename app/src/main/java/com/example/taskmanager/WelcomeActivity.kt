package com.example.taskmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        // Find button using generic View ID
        val btnNavigateToTasks = findViewById<Button>(R.id.btnNavigateToTasks)

        btnNavigateToTasks.setOnClickListener {
            val intent = Intent(this@WelcomeActivity, MainActivity::class.java)
            startActivity(intent)
            finish() // Prevents going back to welcome screen on Back button press
        }
    }
}