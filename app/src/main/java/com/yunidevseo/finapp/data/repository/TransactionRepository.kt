package com.yunidevseo.finapp.data.repository

import androidx.lifecycle.LiveData
import com.yunidevseo.finapp.data.dao.TransactionDao
import com.yunidevseo.finapp.data.model.TransactionEntity

class TransactionRepository(private val transactionDao: TransactionDao) {

    val allTransactions: LiveData<List<TransactionEntity>> = transactionDao.getAllTransactions()

    suspend fun insert(transaction: TransactionEntity) {
        transactionDao.insert(transaction)
    }

    suspend fun update(transaction: TransactionEntity) {
        transactionDao.update(transaction)
    }

    suspend fun delete(transaction: TransactionEntity) {
        transactionDao.delete(transaction)
    }
}
