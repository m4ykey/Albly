package com.m4ykey.core.database.dao

import androidx.paging.PagingSource
import androidx.room3.Dao
import androidx.room3.DaoReturnTypeConverters
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy.Companion.REPLACE
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Upsert
import androidx.room3.paging.PagingSourceDaoReturnTypeConverter
import com.m4ykey.core.database.model.artist.ArtistReleaseCursor
import com.m4ykey.core.database.model.artist.ArtistReleaseEntity

@Dao
@DaoReturnTypeConverters(PagingSourceDaoReturnTypeConverter::class)
interface ArtistReleaseDao {

    @Transaction
    suspend fun replaceItems(
        artistId : Int,
        items : List<ArtistReleaseEntity>,
        cursor : ArtistReleaseCursor
    ) {
        clearItems(artistId)
        insertItems(items)
        upsertCursor(cursor)
    }

    @Query("select * from artist_release_entity where artistId = :artistId order by position asc")
    fun pagingSource(artistId : Int) : PagingSource<Int, ArtistReleaseEntity>

    @Query("select * from artist_release_cursor where artistId = :artistId")
    suspend fun cursor(artistId : Int) : ArtistReleaseCursor?

    @Query("select count(*) from artist_release_entity where artistId = :artistId")
    suspend fun countItems(artistId : Int) : Int

    @Upsert
    suspend fun upsertCursor(cursor : ArtistReleaseCursor)

    @Insert(onConflict = REPLACE)
    suspend fun insertItems(items : List<ArtistReleaseEntity>)

    @Query("delete from artist_release_entity where artistId = :artistId")
    suspend fun clearItems(artistId : Int)

}