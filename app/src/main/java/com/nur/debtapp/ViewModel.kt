package com.nur.debtapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DebtViewModel(private val dao: Dao): ViewModel() {

    val debtList: StateFlow<List<DebtModel>> = dao.getAllDebts().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    companion object{
        fun Factory(dao: Dao): ViewModelProvider.Factory = object: ViewModelProvider.Factory{
            @Suppress("UNCHECKED_CAST") override fun <T: ViewModel> create(modelClass: Class<T>): T {
                return DebtViewModel(dao = dao) as T
            }
        }
    }

    fun AddDebt(name: String, amount: Int, owesMe: Boolean) {
        viewModelScope.launch {
            dao.addDebt(
                DebtModel(
                    name = name,
                    amount = amount,
                    owesMe = owesMe
                )
            )
        }
    }
}