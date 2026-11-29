package com.m4ykey.core.database.model.album

import androidx.room3.Embedded
import androidx.room3.Relation

data class AlbumWithStates(
    @Embedded val albumEntity: AlbumEntity,
    @Relation(
        parentColumns = ["id"],
        entityColumns = ["id"]
    )
    val isAlbumSaved: IsAlbumSaved?,
    @Relation(
        parentColumns = ["id"],
        entityColumns = ["id"]
    )
    val isListenLaterSaved: IsListenLaterSaved?
)