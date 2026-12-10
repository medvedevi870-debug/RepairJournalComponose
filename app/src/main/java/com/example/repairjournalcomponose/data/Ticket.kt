package com.example.repairjournalcomponose.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tickets")
data class Ticket(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String,
    val cabinet: String,
    val category: String,
    val priority: String,
    val status: String,
    val imagePath: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)