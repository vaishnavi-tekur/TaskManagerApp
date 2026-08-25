package com.example.taskmanager

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val spinnerPriority = findViewById<Spinner>(R.id.spinnerPriority)
        val btnAddTask = findViewById<Button>(R.id.btnAddTask)

        val priorities = arrayOf("Low", "Medium", "High")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, priorities)
        spinnerPriority?.adapter = spinnerAdapter

        btnAddTask?.setOnClickListener {
            val title = etTitle?.text?.toString()?.trim() ?: ""
            val description = etDescription?.text?.toString()?.trim() ?: ""
            val priority = spinnerPriority?.selectedItem?.toString() ?: "Low"

            if (title.isEmpty()) {
                Toast.makeText(this, "Please enter a task title", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resultIntent = Intent()
            resultIntent.putExtra("title", title)
            resultIntent.putExtra("desc", description)
            resultIntent.putExtra("priority", priority)
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}
