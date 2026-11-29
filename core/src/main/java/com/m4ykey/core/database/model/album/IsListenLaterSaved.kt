package com.m4ykey.core.database.model.album

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "is_listen_later_saved_table")
data class IsListenLaterSaved(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "id") val id : Int,
    @ColumnInfo("isListenLater") val isListenLaterSaved : Boolean
)