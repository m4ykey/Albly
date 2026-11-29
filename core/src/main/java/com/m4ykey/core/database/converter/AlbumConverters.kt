package com.m4ykey.core.database.converter

import androidx.room3.ColumnTypeConverter
import com.m4ykey.core.database.decode
import com.m4ykey.core.database.encode
import com.m4ykey.core.database.model.album.AlbumArtistEntity
import com.m4ykey.core.database.model.album.TrackEntity

class AlbumConverters {

    @ColumnTypeConverter
    fun fromArtistList(value : List<AlbumArtistEntity>) : String = encode(value)

    @ColumnTypeConverter
    fun toArtistList(value : String) : List<AlbumArtistEntity> = decode(value)

    @ColumnTypeConverter
    fun fromTrackList(value : List<TrackEntity>) : String = encode(value)

    @ColumnTypeConverter
    fun toTrackList(value : String) : List<TrackEntity> = decode(value)

}