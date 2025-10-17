package com.example.taskapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.taskapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TaskViewModel by viewModels()
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupClickListeners()
        setupObservers()
    }

    private fun setupRecyclerView() {
        adapter = TaskAdapter(
            onCheckboxClick = { itemId, isCompleted ->
                viewModel.toggleCompletion(itemId, isCompleted)
            },
            onDeleteClick = { TaskItem ->
                viewModel.delete(TaskItem)
            }
        )

        binding.rvTaskItems.layoutManager = LinearLayoutManager(this)
        binding.rvTaskItems.adapter = adapter
    }

    private fun setupObservers() {
        viewModel.allItems.observe(this, Observer { items ->
            adapter.submitList(items)
        })
    }

    private fun setupClickListeners() {
        binding.btnAdd.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            if (title.isNotEmpty()) {
                val newItem = TaskItem(
                    title = title,
                    description = "Описание задачи",
                    priority = (1..3).random() // Случайный приоритет для демонстрации
                )
                viewModel.insert(newItem)
                binding.etTitle.text.clear()
            }
        }

        binding.btnClearCompleted.setOnClickListener {
            viewModel.deleteCompleted()
        }
    }
}