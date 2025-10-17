package com.example.taskapp
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TaskRepository
    val allItems: LiveData<List<TaskItem>>

    init {
        val taskDao = AppDatabase.getInstance(application).taskDao()
        repository = TaskRepository(taskDao)
        allItems = repository.allItems
    }

    fun insert(item: TaskItem) = viewModelScope.launch {
        repository.insert(item)
    }

    fun update(item: TaskItem) = viewModelScope.launch {
        repository.update(item)
    }

    fun delete(item: TaskItem) = viewModelScope.launch {
        repository.delete(item)
    }

    fun toggleCompletion(itemId: Long, completed: Boolean) = viewModelScope.launch {
        repository.toggleCompletion(itemId, completed)
    }

    fun deleteCompleted() = viewModelScope.launch {
        repository.deleteCompleted()
    }
}