package com.yunidevseo.finapp.data.model

data class Transaction(
    val id: Long,
    val description: String,
    val amount: Double,
    val date: String,
    val category: String,
    val isExpense: Boolean
)
