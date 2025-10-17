package com.example.taskapp
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "task_items")
data class TaskItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val title: String,

    val description: String = "",

    val isCompleted: Boolean = false,

    val createdAt: Long = System.currentTimeMillis(),

    val priority: Int = 1 // 1 - низкий, 2 - средний, 3 - высокий
) {
    fun getFormattedDate(): String {
        return android.text.format.DateFormat.format("dd.MM.yyyy HH:mm", Date(createdAt)).toString()
    }
}