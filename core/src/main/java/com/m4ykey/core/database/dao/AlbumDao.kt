package com.m4ykey.core.database.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy.Companion.REPLACE
import androidx.room3.Query
import androidx.room3.Transaction
import com.m4ykey.core.database.model.album.AlbumEntity
import com.m4ykey.core.database.model.album.AlbumListItem
import com.m4ykey.core.database.model.album.AlbumWithStates
import com.m4ykey.core.database.model.album.IsAlbumSaved
import com.m4ykey.core.database.model.album.IsListenLaterSaved
import kotlinx.coroutines.flow.Flow

@Dao
interface AlbumDao {

    @Insert(onConflict = REPLACE)
    suspend fun insertAlbum(album : AlbumEntity)

    @Insert(onConflict = REPLACE)
    suspend fun insertSavedAlbum(isAlbumSaved: IsAlbumSaved)

    @Insert(onConflict = REPLACE)
    suspend fun insertListenLaterSaved(isListenLaterSaved: IsListenLaterSaved)

    @Query("SELECT * FROM is_album_saved_table WHERE id = :id")
    fun getSavedAlbumState(id : Int) : IsAlbumSaved?

    @Query("SELECT * FROM is_listen_later_saved_table WHERE id = :id")
    fun getSavedListenLaterState(id : Int) : IsListenLaterSaved?

    @Transaction
    @Query("SELECT * FROM album_table WHERE id = :id")
    suspend fun getAlbumWithStates(id : Int) : AlbumWithStates?

    @Query("DELETE FROM album_table WHERE id = :id")
    suspend fun deleteAlbum(id : Int)

    @Query("DELETE FROM is_listen_later_saved_table WHERE id = :id")
    suspend fun deleteSavedListenLaterState(id : Int)

    @Query("DELETE FROM is_album_saved_table WHERE id = :id")
    suspend fun deleteSavedAlbumState(id : Int)

    @Query("""
        SELECT 
            album_table.id, 
            album_table.title, 
            album_table.artist,
            album_table.image
        FROM album_table
        INNER JOIN is_album_saved_table ON album_table.id = is_album_saved_table.id
        WHERE is_album_saved_table.isAlbumSaved = 1
        AND (
            album_table.title LIKE '%' || :query || '%'
            OR
            album_table.artist LIKE '%' || :query || '%'
        )
        ORDER BY album_table.save_time DESC
    """)
    fun getSavedAlbumsLatest(query : String) : Flow<List<AlbumListItem>>

    @Query("""
        SELECT 
            album_table.id, 
            album_table.title, 
            album_table.artist,
            album_table.image
        FROM album_table
        INNER JOIN is_album_saved_table ON album_table.id = is_album_saved_table.id
        WHERE is_album_saved_table.isAlbumSaved = 1
        AND (
            album_table.title LIKE '%' || :query || '%'
            OR
            album_table.artist LIKE '%' || :query || '%'
        )
        ORDER BY album_table.save_time ASC
    """)
    fun getSavedAlbumsOldest(query : String) : Flow<List<AlbumListItem>>

    @Query("""
        SELECT 
            album_table.id, 
            album_table.title, 
            album_table.artist,
            album_table.image
        FROM album_table
        INNER JOIN is_album_saved_table ON album_table.id = is_album_saved_table.id
        WHERE is_album_saved_table.isAlbumSaved = 1
        AND (
            album_table.title LIKE '%' || :query || '%'
            OR
            album_table.artist LIKE '%' || :query || '%'
        )
        ORDER BY album_table.title ASC
    """)
    fun getSavedAlbumsAlphabetical(query : String) : Flow<List<AlbumListItem>>

    @Query("""
        SELECT 
            album_table.id, 
            album_table.title, 
            album_table.artist,
            album_table.image
        FROM album_table
        INNER JOIN is_listen_later_saved_table ON album_table.id = is_listen_later_saved_table.id
        WHERE is_listen_later_saved_table.isListenLater = 1 ORDER BY title ASC
    """)
    suspend fun getListenLaterAlbums() : List<AlbumListItem>

    @Query("""
        SELECT album_table.* FROM album_table
        INNER JOIN is_listen_later_saved_table ON album_table.id = is_listen_later_saved_table.id
        WHERE is_listen_later_saved_table.isListenLater = 1 ORDER BY RANDOM() LIMIT 1
    """)
    fun getRandomAlbum() : Flow<AlbumEntity>

    @Query("SELECT EXISTS(SELECT 1 FROM album_table WHERE id = :id)")
    suspend fun isAlbumStored(id : Int) : Boolean

    @Query("""
        SELECT COUNT(*) FROM album_table
        WHERE id NOT IN (SELECT id FROM is_album_saved_table)
        AND id NOT IN (SELECT id FROM is_listen_later_saved_table)
    """)
    suspend fun countCachedAlbums() : Int

    @Query("""
        DELETE FROM album_table
        WHERE id IN (
            SELECT id FROM album_table
            WHERE id NOT IN (SELECT id FROM is_album_saved_table)
            AND id NOT IN (SELECT id FROM is_listen_later_saved_table)
            ORDER BY save_time ASC
            LIMIT :limit
        )
    """)
    suspend fun deleteOldestCachedAlbums(limit : Int)

}