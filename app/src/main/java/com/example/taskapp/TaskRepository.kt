package com.example.taskapp
import androidx.lifecycle.LiveData
class TaskRepository(private val taskDao: TaskDao) {

    val allItems: LiveData<List<TaskItem>> = taskDao.getAllItems()

    suspend fun insert(item: TaskItem): Long {
        return taskDao.insert(item)
    }

    suspend fun update(item: TaskItem) {
        taskDao.update(item)
    }

    suspend fun delete(item: TaskItem) {
        taskDao.delete(item)
    }

    suspend fun toggleCompletion(itemId: Long, completed: Boolean) {
        taskDao.updateCompletion(itemId, completed)
    }

    suspend fun deleteCompleted() {
        taskDao.deleteCompleted()
    }
}