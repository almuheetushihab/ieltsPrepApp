package com.ieltsprep.app.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.ieltsprep.app.data.local.entity.ResourceEntity
import com.ieltsprep.app.data.local.entity.VideoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ResourceDao {
    @Query("SELECT * FROM resource ORDER BY title COLLATE NOCASE")
    fun observeResources(): Flow<List<ResourceEntity>>

    @Query("SELECT * FROM resource WHERE category = :category ORDER BY title COLLATE NOCASE")
    fun observeByCategory(category: String): Flow<List<ResourceEntity>>

    @Query("SELECT * FROM resource WHERE id = :id")
    suspend fun getById(id: Long): ResourceEntity?

    @Upsert
    suspend fun upsertResources(resources: List<ResourceEntity>)

    @Query("UPDATE resource SET localPath = :path WHERE id = :id")
    suspend fun setLocalPath(id: Long, path: String?)

    @Query("UPDATE resource SET favourite = :favourite WHERE id = :id")
    suspend fun setFavourite(id: Long, favourite: Boolean)

    @Query("UPDATE resource SET lastPage = :page WHERE id = :id")
    suspend fun setLastPage(id: Long, page: Int)

    @Query("SELECT * FROM video ORDER BY level, title COLLATE NOCASE")
    fun observeVideos(): Flow<List<VideoEntity>>

    @Upsert
    suspend fun upsertVideos(videos: List<VideoEntity>)
}
