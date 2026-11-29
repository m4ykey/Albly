package com.m4ykey.core.database.converter

import androidx.room3.ColumnTypeConverter
import com.m4ykey.core.database.decode
import com.m4ykey.core.database.encode
import com.m4ykey.core.database.model.artist.ImageEntity

class ArtistConverters {

    @ColumnTypeConverter
    fun fromImageList(value : List<ImageEntity>) : String = encode(value)

    @ColumnTypeConverter
    fun toImageList(value : String) : List<ImageEntity> = decode(value)

    @ColumnTypeConverter
    fun fromUrlList(value : List<String>) : String = encode(value)

    @ColumnTypeConverter
    fun toUrlList(value : String) : List<String> = decode(value)

}