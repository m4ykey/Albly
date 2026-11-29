package com.m4ykey.core.database.model.search

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(
    tableName = "search_item_table",
    indices = [Index(value = ["text"], unique = true)]
)
data class SearchItem(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "id") val id : Int = 0,
    @ColumnInfo(name = "text") val text : String
)
