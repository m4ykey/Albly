package com.m4ykey.core.database.model.album

import androidx.room3.ColumnInfo
import kotlinx.serialization.Serializable

@Serializable
data class TrackEntity(
    @ColumnInfo("position") val position : String,
    @ColumnInfo("title") val title : String,
    @ColumnInfo("duration") val duration : String,
    @ColumnInfo("track_id") val track_id : Int
)
