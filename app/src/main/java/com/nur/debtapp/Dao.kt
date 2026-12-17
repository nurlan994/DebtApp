package com.nur.debtapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface Dao{

    @Query("SELECT * FROM Debts")
    fun getAllDebts(): Flow<List<DebtModel>>

    @Insert
    suspend fun addDebt(debt: DebtModel)
}