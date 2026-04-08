package com.example.taskxp.ui.task

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.taskxp.R
import com.example.taskxp.data.database.AppDatabase
import com.example.taskxp.data.model.Task
import kotlinx.coroutines.launch

class TaskListActivity : AppCompatActivity() {

    private lateinit var btnAddTask: Button
    private lateinit var tvEmptyTasks: TextView
    private lateinit var listViewTasks: ListView

    private var taskList: List<Task> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_list)

        btnAddTask = findViewById(R.id.btnAddTask)
        tvEmptyTasks = findViewById(R.id.tvEmptyTasks)
        listViewTasks = findViewById(R.id.listViewTasks)

        btnAddTask.setOnClickListener {
            val intent = Intent(this, TaskFormActivity::class.java)
            startActivity(intent)
        }

        listViewTasks.setOnItemClickListener { _, _, position, _ ->
            val selectedTask = taskList[position]
            showTaskOptions(selectedTask)
        }

        listViewTasks.setOnItemLongClickListener { _, _, position, _ ->
            val selectedTask = taskList[position]

            AlertDialog.Builder(this)
                .setTitle("Excluir tarefa")
                .setMessage("Deseja excluir a tarefa \"${selectedTask.title}\"?")
                .setPositiveButton("Sim") { _, _ ->
                    deleteTask(selectedTask.id)
                }
                .setNegativeButton("Não", null)
                .show()

            true
        }
    }

    override fun onResume() {
        super.onResume()
        loadTasks()
    }

    private fun loadTasks() {
        lifecycleScope.launch {
            taskList = AppDatabase.getDatabase(this@TaskListActivity)
                .taskDao()
                .getAllTasks()

            if (taskList.isEmpty()) {
                tvEmptyTasks.visibility = View.VISIBLE
                listViewTasks.visibility = View.GONE
            } else {
                tvEmptyTasks.visibility = View.GONE
                listViewTasks.visibility = View.VISIBLE

                val taskTexts = taskList.map {
                    val status = if (it.isCompleted) "Concluída" else "Pendente"
                    "Título: ${it.title}\nCategoria: ${it.category}\nDificuldade: ${it.difficulty}\nStatus: $status"
                }

                val adapter = ArrayAdapter(
                    this@TaskListActivity,
                    android.R.layout.simple_list_item_1,
                    taskTexts
                )

                listViewTasks.adapter = adapter
            }
        }
    }

    private fun showTaskOptions(task: Task) {
        val toggleOption = if (task.isCompleted) "Marcar como pendente" else "Marcar como concluída"

        val options = arrayOf("Editar", toggleOption)

        AlertDialog.Builder(this)
            .setTitle(task.title)
            .setItems(options) { _, which ->
                when (which) {
                    0 -> {
                        val intent = Intent(this, TaskFormActivity::class.java)
                        intent.putExtra("task_id", task.id)
                        startActivity(intent)
                    }
                    1 -> {
                        toggleTaskStatus(task)
                    }
                }
            }
            .show()
    }

    private fun toggleTaskStatus(task: Task) {
        lifecycleScope.launch {
            val updatedTask = task.copy(isCompleted = !task.isCompleted)

            AppDatabase.getDatabase(this@TaskListActivity)
                .taskDao()
                .update(updatedTask)

            loadTasks()
        }
    }

    private fun deleteTask(taskId: Int) {
        lifecycleScope.launch {
            AppDatabase.getDatabase(this@TaskListActivity)
                .taskDao()
                .deleteById(taskId)

            loadTasks()
        }
    }
}