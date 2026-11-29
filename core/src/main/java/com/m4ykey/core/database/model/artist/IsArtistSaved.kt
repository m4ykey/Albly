package com.m4ykey.core.database.model.artist

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "is_artist_saved_table")
data class IsArtistSaved(
    @ColumnInfo("id") @PrimaryKey(autoGenerate = false) val id : Int,
    @ColumnInfo("isArtistSaved") val isArtistSaved : Boolean
)
