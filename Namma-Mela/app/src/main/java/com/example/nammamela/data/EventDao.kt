package com.example.nammamela.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDao {
    @Query("SELECT * FROM events ORDER BY id DESC")
    fun observeEvents(): Flow<List<Event>>

    @Insert
    suspend fun insert(event: Event)
}
