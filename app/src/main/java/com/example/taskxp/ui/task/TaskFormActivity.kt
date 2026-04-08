package com.example.taskxp.ui.task

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.taskxp.R
import com.example.taskxp.data.database.AppDatabase
import com.example.taskxp.data.model.Task
import kotlinx.coroutines.launch
import java.text.Normalizer

class TaskFormActivity : AppCompatActivity() {

    private lateinit var etTaskTitle: EditText
    private lateinit var etTaskDescription: EditText
    private lateinit var etTaskCategory: EditText
    private lateinit var spinnerTaskDifficulty: Spinner
    private lateinit var btnSaveTask: Button

    private var taskId: Int = 0
    private var isEditMode: Boolean = false
    private var currentCompletedStatus: Boolean = false

    private val difficultyOptions = arrayOf("Fácil", "Média", "Difícil")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_form)

        etTaskTitle = findViewById(R.id.etTaskTitle)
        etTaskDescription = findViewById(R.id.etTaskDescription)
        etTaskCategory = findViewById(R.id.etTaskCategory)
        spinnerTaskDifficulty = findViewById(R.id.spinnerTaskDifficulty)
        btnSaveTask = findViewById(R.id.btnSaveTask)

        setupSpinner()

        taskId = intent.getIntExtra("task_id", 0)

        if (taskId != 0) {
            isEditMode = true
            loadTaskData()
        }

        btnSaveTask.setOnClickListener {
            saveTask()
        }
    }

    private fun setupSpinner() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            difficultyOptions
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTaskDifficulty.adapter = adapter
    }

    private fun loadTaskData() {
        lifecycleScope.launch {
            val task = AppDatabase.getDatabase(this@TaskFormActivity)
                .taskDao()
                .getTaskById(taskId)

            if (task != null) {
                etTaskTitle.setText(task.title)
                etTaskDescription.setText(task.description)
                etTaskCategory.setText(task.category)
                currentCompletedStatus = task.isCompleted

                val normalizedDifficulty = normalize(task.difficulty)

                val spinnerPosition = when (normalizedDifficulty) {
                    "facil" -> 0
                    "media" -> 1
                    "dificil" -> 2
                    else -> 0
                }

                spinnerTaskDifficulty.setSelection(spinnerPosition)
                btnSaveTask.text = "Atualizar tarefa"
            }
        }
    }

    private fun saveTask() {
        val title = etTaskTitle.text.toString().trim()
        val description = etTaskDescription.text.toString().trim()
        val category = etTaskCategory.text.toString().trim()
        val difficulty = spinnerTaskDifficulty.selectedItem.toString()

        if (title.isEmpty() || description.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            val taskDao = AppDatabase.getDatabase(this@TaskFormActivity).taskDao()

            if (isEditMode) {
                val updatedTask = Task(
                    id = taskId,
                    title = title,
                    description = description,
                    category = category,
                    difficulty = difficulty,
                    isCompleted = currentCompletedStatus
                )
                taskDao.update(updatedTask)
                Toast.makeText(this@TaskFormActivity, "Tarefa atualizada com sucesso", Toast.LENGTH_SHORT).show()
            } else {
                val newTask = Task(
                    title = title,
                    description = description,
                    category = category,
                    difficulty = difficulty,
                    isCompleted = false
                )
                taskDao.insert(newTask)
                Toast.makeText(this@TaskFormActivity, "Tarefa salva com sucesso", Toast.LENGTH_SHORT).show()
            }

            finish()
        }
    }

    private fun normalize(text: String): String {
        val normalized = Normalizer.normalize(text, Normalizer.Form.NFD)
        return normalized.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
            .lowercase()
            .trim()
    }
}