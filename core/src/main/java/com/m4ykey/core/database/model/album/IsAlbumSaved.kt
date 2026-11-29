package com.m4ykey.core.database.model.album

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "is_album_saved_table")
data class IsAlbumSaved(
    @ColumnInfo("id") @PrimaryKey(autoGenerate = false) val id : Int,
    @ColumnInfo("isAlbumSaved") val isAlbumSaved : Boolean
)