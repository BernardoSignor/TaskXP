package com.example.taskxp.ui.task

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.taskxp.R
import com.example.taskxp.data.model.Task

class TaskAdapter(
    context: Context,
    private val tasks: List<Task>
) : ArrayAdapter<Task>(context, 0, tasks) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_task, parent, false)

        val task = tasks[position]

        val tvTitle = view.findViewById<TextView>(R.id.tvItemTaskTitle)
        val tvCategory = view.findViewById<TextView>(R.id.tvItemTaskCategory)
        val tvDifficulty = view.findViewById<TextView>(R.id.tvItemTaskDifficulty)
        val tvStatus = view.findViewById<TextView>(R.id.tvItemTaskStatus)

        tvTitle.text = task.title
        tvCategory.text = "Categoria: ${task.category}"
        tvDifficulty.text = "Dificuldade: ${task.difficulty}"

        if (task.isCompleted) {
            tvStatus.text = "Status: Concluída"
            tvStatus.setTextColor(context.getColor(R.color.success))
        } else {
            tvStatus.text = "Status: Pendente"
            tvStatus.setTextColor(context.getColor(R.color.warning))
        }

        return view
    }
}