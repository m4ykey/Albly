package com.m4ykey.core.database.model.album

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "new_release_cursor")
data class NewReleaseCursor(
    @PrimaryKey val id : Int = 0,
    val fetchedAt : Long,
    val nextPage : Int?
)
