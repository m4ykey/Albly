package com.m4ykey.core.database.model.artist

import androidx.room3.Embedded
import androidx.room3.Relation

data class ArtistWithStates(
    @Embedded val artistEntity: ArtistEntity,
    @Relation(
        parentColumns = ["id"],
        entityColumns = ["id"]
    )
    val isArtistSaved: IsArtistSaved?
)
