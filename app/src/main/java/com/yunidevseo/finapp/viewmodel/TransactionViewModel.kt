package com.yunidevseo.finapp.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.yunidevseo.finapp.data.db.AppDatabase
import com.yunidevseo.finapp.data.model.TransactionEntity
import com.yunidevseo.finapp.data.repository.TransactionRepository
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class TransactionViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TransactionRepository
    val allTransactions: LiveData<List<TransactionEntity>>

    init {
        val transactionDao = AppDatabase.getDatabase(application).transactionDao()
        repository = TransactionRepository(transactionDao)
        allTransactions = repository.allTransactions
    }

    fun insert(transaction: TransactionEntity) = viewModelScope.launch {
        repository.insert(transaction)
    }

    fun update(transaction: TransactionEntity) = viewModelScope.launch {
        repository.update(transaction)
    }

    fun delete(transaction: TransactionEntity) = viewModelScope.launch {
        repository.delete(transaction)
    }
}
