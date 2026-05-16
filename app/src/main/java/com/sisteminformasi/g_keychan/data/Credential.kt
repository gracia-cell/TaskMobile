package com.sisteminformasi.g_keychan.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "credentials")
data class Credential(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val username: String,
    val password: String,
    val apiKey: String?,
    val token: String?,
    val category: String,
    val createdAt: Long = System.currentTimeMillis()
)
