package com.m4ykey.core.database.model.lyrics

import androidx.room3.Embedded
import androidx.room3.Relation

data class LyricsWithState(
    @Embedded val lyricsEntity: LyricsEntity,
    @Relation(
        parentColumns = ["remote_id"],
        entityColumns = ["remote_id"]
    )
    val isLyricsSaved: IsLyricsSaved?
)
