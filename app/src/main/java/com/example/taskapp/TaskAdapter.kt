package com.example.taskapp

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.taskapp.databinding.ItemTaskBinding

class TaskAdapter(
    private val onCheckboxClick: (Long, Boolean) -> Unit,
    private val onDeleteClick: (TaskItem) -> Unit
) : ListAdapter<TaskItem, TaskAdapter.TaskViewHolder>(DiffCallback) {

    inner class TaskViewHolder(private val binding: ItemTaskBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(TaskItem: TaskItem) {
            binding.tvTitle.text = TaskItem.title
            binding.tvDate.text = TaskItem.getFormattedDate()
            binding.cbCompleted.isChecked = TaskItem.isCompleted

            // Зачеркиваем текст если задача выполнена
            if (TaskItem.isCompleted) {
                binding.tvTitle.paintFlags = binding.tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                binding.tvTitle.paintFlags = binding.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            // Устанавливаем цвет приоритета
            val priorityColor = when (TaskItem.priority) {
                3 -> ContextCompat.getColor(binding.root.context, R.color.priority_high)
                2 -> ContextCompat.getColor(binding.root.context, R.color.priority_medium)
                else -> ContextCompat.getColor(binding.root.context, R.color.priority_low)
            }
            binding.viewPriority.setBackgroundColor(priorityColor)

            // Обработчики кликов
            binding.cbCompleted.setOnClickListener {
                onCheckboxClick(TaskItem.id, binding.cbCompleted.isChecked)
            }
            binding.btnDelete.setOnClickListener {
                onDeleteClick(TaskItem)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<TaskItem>() {
        override fun areItemsTheSame(oldItem: TaskItem, newItem: TaskItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: TaskItem, newItem: TaskItem): Boolean {
            return oldItem == newItem
        }
    }
}