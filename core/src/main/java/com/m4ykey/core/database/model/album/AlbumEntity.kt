package com.m4ykey.core.database.model.album

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "album_table")
data class AlbumEntity(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo("id") val id : Int,
    @ColumnInfo("title") val title : String,
    @ColumnInfo("year") val year : Int,
    @ColumnInfo("trackList") val trackList : List<TrackEntity>,
    @ColumnInfo("artist") val artistList : List<AlbumArtistEntity>,
    @ColumnInfo("image") val image : String,
    @ColumnInfo("save_time") val save_time : Long? = null,
    @ColumnInfo("uri") val uri : String
)
