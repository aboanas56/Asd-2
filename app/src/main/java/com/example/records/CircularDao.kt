package com.example.records

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CircularDao {

    @Insert
    suspend fun insert(circular: CircularEntity)

    @Delete
    suspend fun delete(circular: CircularEntity)

    @Query("SELECT * FROM circulars ORDER BY id DESC")
    suspend fun getAll(): List<CircularEntity>

    @Query(
        """
        SELECT * FROM circulars
        WHERE circularNumber LIKE :q
           OR subject LIKE :q
           OR itemName LIKE :q
           OR tariffCode LIKE :q
           OR exemptionCode LIKE :q
        ORDER BY id DESC
        """
    )
    suspend fun search(q: String): List<CircularEntity>
}

