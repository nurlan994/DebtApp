package com.nur.debtapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Debts")
data class DebtModel(
    @PrimaryKey val id: Int = 0,
    val name: String,
    val amount: Int,
    var owesMe: Boolean
)