package com.example.taskxp.ui.main.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.taskxp.R
import com.example.taskxp.data.database.AppDatabase
import kotlinx.coroutines.launch
import java.text.Normalizer

class HomeFragment : Fragment() {

    private lateinit var tvHomeTotalTasks: TextView
    private lateinit var tvHomeXp: TextView
    private lateinit var tvHomeLevel: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        tvHomeTotalTasks = view.findViewById(R.id.tvHomeTotalTasks)
        tvHomeXp = view.findViewById(R.id.tvHomeXp)
        tvHomeLevel = view.findViewById(R.id.tvHomeLevel)

        return view
    }

    override fun onResume() {
        super.onResume()
        loadHomeData()
    }

    private fun loadHomeData() {
        lifecycleScope.launch {
            val tasks = AppDatabase.getDatabase(requireContext()).taskDao().getAllTasks()

            var easyCompleted = 0
            var mediumCompleted = 0
            var hardCompleted = 0

            for (task in tasks) {
                if (task.isCompleted) {
                    when (normalize(task.difficulty)) {
                        "facil" -> easyCompleted++
                        "media" -> mediumCompleted++
                        "dificil" -> hardCompleted++
                    }
                }
            }

            val totalTasks = tasks.size
            val totalXp = (easyCompleted * 10) + (mediumCompleted * 20) + (hardCompleted * 30)
            val level = calculateLevel(totalXp)

            tvHomeTotalTasks.text = "Total de tarefas: $totalTasks"
            tvHomeXp.text = "XP atual: $totalXp"
            tvHomeLevel.text = "Nível atual: $level"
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