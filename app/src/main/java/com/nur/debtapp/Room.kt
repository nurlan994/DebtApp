package com.nur.debtapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [DebtModel::class], version = 1)
abstract class DebtDatabase: RoomDatabase() {
    abstract fun debtDao(): Dao

    companion object{
        @Volatile private var INSTANCE: DebtDatabase? = null
        fun getInstance(context: Context): DebtDatabase = INSTANCE?: synchronized(this) { INSTANCE?: Room.databaseBuilder(
            context.applicationContext,
            DebtDatabase::class.java,
            "Debts"
        ).build().also { INSTANCE = it }
        }

    }
}