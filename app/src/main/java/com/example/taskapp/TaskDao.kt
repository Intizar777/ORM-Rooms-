package com.example.taskapp

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface TaskDao {

    @Insert
    suspend fun insert(item: TaskItem): Long

    @Query("SELECT * FROM task_items ORDER BY createdAt DESC")
    fun getAllItems(): LiveData<List<TaskItem>>

    @Update
    suspend fun update(item: TaskItem)

    @Delete
    suspend fun delete(item: TaskItem)

    @Query("UPDATE task_items SET isCompleted = :completed WHERE id = :itemId")
    suspend fun updateCompletion(itemId: Long, completed: Boolean)

    @Query("DELETE FROM task_items WHERE isCompleted = 1")
    suspend fun deleteCompleted()
}