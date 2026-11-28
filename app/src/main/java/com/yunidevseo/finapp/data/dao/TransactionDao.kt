package com.yunidevseo.finapp.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.yunidevseo.finapp.data.model.TransactionEntity

@Dao
interface TransactionDao {

    // Inserta una transacción; si ya existe con la misma clave, la reemplaza
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transaction: TransactionEntity)

    // Actualiza una transacción existente
    @Update
    suspend fun update(transaction: TransactionEntity)

    // Elimina una transacción
    @Delete
    suspend fun delete(transaction: TransactionEntity)

    // Consulta todas las transacciones, ordenadas por fecha descendente
    // LiveData permitirá observar cambios automáticamente
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): LiveData<List<TransactionEntity>>
}
