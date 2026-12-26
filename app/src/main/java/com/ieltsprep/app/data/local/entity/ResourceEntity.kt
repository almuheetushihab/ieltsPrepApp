package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "resource")
data class ResourceEntity(
    @PrimaryKey val id: Long,
    val title: String,
    val author: String,
    val category: String,
    val level: String,
    val fileUrl: String,
    val sizeMb: Double,
    val licence: String,
    val source: String,
    /** Bumps when the owner uploads a newer file. */
    val version: Int = 1,
    /** Path inside the app private storage once downloaded. */
    val localPath: String? = null,
    val favourite: Boolean = false,
    val lastPage: Int = 0,
)
