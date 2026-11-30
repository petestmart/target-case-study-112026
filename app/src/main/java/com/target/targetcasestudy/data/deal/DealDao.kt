package com.target.targetcasestudy.data.deal

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface DealDao {
    @Query("SELECT * FROM deals")
    suspend fun getAllDeals(): List<DealEntity>

    @Query("SELECT * FROM deals WHERE id = :id")
    suspend fun getDealById(id: Int): DealEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDeals(deals: List<DealEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDeal(deal: DealEntity)
}