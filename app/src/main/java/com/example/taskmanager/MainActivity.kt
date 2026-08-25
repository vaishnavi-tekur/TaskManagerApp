package com.example.taskmanager

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val taskList = mutableListOf<Task>()
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val spinnerPriority = findViewById<Spinner>(R.id.spinnerPriority)
        val btnAddTask = findViewById<Button>(R.id.btnAddTask)
        val rvTasks = findViewById<RecyclerView>(R.id.rvTasks)
        val tvEmptyState = findViewById<TextView>(R.id.tvEmptyState)

        // Setup Spinner options
        val priorities = arrayOf("Low", "Medium", "High")
        spinnerPriority.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, priorities)

        // Setup RecyclerView
        adapter = TaskAdapter(taskList) { updateEmptyState(tvEmptyState, rvTasks) }
        rvTasks.adapter = adapter
        rvTasks.layoutManager = LinearLayoutManager(this)

        updateEmptyState(tvEmptyState, rvTasks)

        // Add Task Click Listener
        btnAddTask.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val description = etDescription.text.toString().trim()
            val priority = spinnerPriority.selectedItem.toString()

            // Basic Validation
            if (title.isEmpty()) {
                Toast.makeText(this, "Task title cannot be empty!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newTask = Task(title = title, description = description, priority = priority)
            taskList.add(newTask)
            adapter.notifyItemInserted(taskList.size - 1)

            // Clear inputs
            etTitle.text.clear()
            etDescription.text.clear()
            spinnerPriority.setSelection(0)

            updateEmptyState(tvEmptyState, rvTasks)
        }
    }

    private fun updateEmptyState(tvEmptyState: TextView, rvTasks: RecyclerView) {
        if (taskList.isEmpty()) {
            tvEmptyState.visibility = View.VISIBLE
            rvTasks.visibility = View.GONE
        } else {
            tvEmptyState.visibility = View.GONE
            rvTasks.visibility = View.VISIBLE
        }
    }
}