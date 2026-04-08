package com.example.taskxp.ui.profile

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.taskxp.R
import com.example.taskxp.data.database.AppDatabase
import kotlinx.coroutines.launch
import java.text.Normalizer

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvTotalTasks: TextView
    private lateinit var tvEasyTasks: TextView
    private lateinit var tvMediumTasks: TextView
    private lateinit var tvHardTasks: TextView
    private lateinit var tvXpTotal: TextView
    private lateinit var tvLevel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        tvTotalTasks = findViewById(R.id.tvTotalTasks)
        tvEasyTasks = findViewById(R.id.tvEasyTasks)
        tvMediumTasks = findViewById(R.id.tvMediumTasks)
        tvHardTasks = findViewById(R.id.tvHardTasks)
        tvXpTotal = findViewById(R.id.tvXpTotal)
        tvLevel = findViewById(R.id.tvLevel)
    }

    override fun onResume() {
        super.onResume()
        loadProfileData()
    }

    private fun loadProfileData() {
        lifecycleScope.launch {
            val taskDao = AppDatabase.getDatabase(this@ProfileActivity).taskDao()
            val tasks = taskDao.getAllTasks()

            var easyCompleted = 0
            var mediumCompleted = 0
            var hardCompleted = 0
            var completedCount = 0
            var pendingCount = 0

            for (task in tasks) {
                if (task.isCompleted) {
                    completedCount++
                    when (normalize(task.difficulty)) {
                        "facil" -> easyCompleted++
                        "media" -> mediumCompleted++
                        "dificil" -> hardCompleted++
                    }
                } else {
                    pendingCount++
                }
            }

            val totalTasks = tasks.size
            val totalXp = (easyCompleted * 10) + (mediumCompleted * 20) + (hardCompleted * 30)
            val level = calculateLevel(totalXp)

            tvTotalTasks.text = "Total de tarefas: $totalTasks\nConcluídas: $completedCount\nPendentes: $pendingCount"
            tvEasyTasks.text = "Concluídas fáceis: $easyCompleted"
            tvMediumTasks.text = "Concluídas médias: $mediumCompleted"
            tvHardTasks.text = "Concluídas difíceis: $hardCompleted"
            tvXpTotal.text = "XP total: $totalXp"
            tvLevel.text = "Nível atual: $level"
        }
    }

    private fun normalize(text: String): String {
        val normalized = Normalizer.normalize(text, Normalizer.Form.NFD)
        return normalized.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
            .lowercase()
            .trim()
    }

    private fun calculateLevel(xp: Int): Int {
        return when {
            xp >= 200 -> 4
            xp >= 100 -> 3
            xp >= 50 -> 2
            else -> 1
        }
    }
}