package com.m4ykey.core.database.model.lyrics

import androidx.room3.ColumnInfo
import androidx.room3.Entity

@Entity(
    tableName = "is_lyrics_saved_table",
    primaryKeys = ["source", "remote_id", "isrc"]
)
data class IsLyricsSaved(
    @ColumnInfo("isLyricsSaved") val isLyricsSaved : Boolean,
    @ColumnInfo("remote_id") val remoteId : Int = 0,
    @ColumnInfo("isrc") val isrc : String = "",
    @ColumnInfo("source") val source : String
)
