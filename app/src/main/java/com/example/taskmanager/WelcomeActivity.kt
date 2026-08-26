package com.example.taskmanager

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import org.json.JSONArray
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class WelcomeActivity : AppCompatActivity() {

    private val taskList = mutableListOf<Task>()
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val rvTasks = findViewById<RecyclerView>(R.id.rvTasksWelcome)
        val tvTaskCount = findViewById<TextView>(R.id.tvTaskCount)
        val tvDate = findViewById<TextView>(R.id.tvDate)
        val fabAddTask = findViewById<FloatingActionButton>(R.id.fabAddTask)

        // Set current date
        val sdf = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
        tvDate.text = sdf.format(Date())

        // Load tasks from JSON
        loadTasksFromJson()

        tvTaskCount.text = taskList.size.toString()

        adapter = TaskAdapter(taskList) { position ->
            if (position != RecyclerView.NO_POSITION) {
                taskList.removeAt(position)
                adapter.notifyItemRemoved(position)
                tvTaskCount.text = taskList.size.toString()
            }
        }
        rvTasks.layoutManager = LinearLayoutManager(this)
        rvTasks.adapter = adapter

        val addTaskLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                val title = data?.getStringExtra("title") ?: ""
                val desc = data?.getStringExtra("desc") ?: ""
                val priority = data?.getStringExtra("priority") ?: "Low"
                
                if (title.isNotEmpty()) {
                    val newTask = Task(title, desc, priority)
                    taskList.add(newTask)
                    adapter.notifyItemInserted(taskList.size - 1)
                    tvTaskCount.text = taskList.size.toString()
                }
            }
        }

        fabAddTask.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            addTaskLauncher.launch(intent)
        }
    }

    private fun loadTasksFromJson() {
        try {
            val inputStream = assets.open("tasks.json")
            val size = inputStream.available()
            val buffer = ByteArray(size)
            inputStream.read(buffer)
            inputStream.close()
            val json = String(buffer, Charsets.UTF_8)
            val jsonArray = JSONArray(json)

            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val task = Task(
                    obj.getString("title"),
                    obj.getString("description"),
                    obj.getString("priority")
                )
                taskList.add(task)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
