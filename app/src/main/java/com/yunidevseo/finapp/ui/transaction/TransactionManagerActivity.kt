package com.yunidevseo.finapp.ui.transaction

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import com.yunidevseo.finapp.R
import com.yunidevseo.finapp.ui.base.BaseDrawerActivity
import com.yunidevseo.finapp.ui.category.CategoryManagerActivity
import com.yunidevseo.finapp.viewmodel.TransactionViewModel
import com.yunidevseo.finapp.data.model.TransactionEntity

class TransactionManagerActivity : BaseDrawerActivity(
    layoutRes = R.layout.activity_transaction_manager,
    titleRes = R.string.nav_transactions
) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rv      = findViewById<RecyclerView>(R.id.recyclerTransactions)
        val btnCats = findViewById<Button>(R.id.btngestcategorias)
        val fab     = findViewById<FloatingActionButton>(R.id.fabAddTransaction)


        rv.layoutManager = LinearLayoutManager(this)

        val viewModel: TransactionViewModel by viewModels()

        // Observar cambios en la base de datos
        viewModel.allTransactions.observe(this) { transactions ->
            rv.adapter = TransactionAdapter(transactions)
        }

        btnCats.setOnClickListener {
            startActivity(Intent(this, CategoryManagerActivity::class.java))
        }

        fab.setOnClickListener {
            val dialogView = layoutInflater.inflate(R.layout.dialog_add_transaction, null)

            val spinnerCategory = dialogView.findViewById<Spinner>(R.id.spinnerCategory)
            val categories = listOf("Alimentos", "Transporte", "Salud", "Entretenimiento", "Otros")

            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerCategory.adapter = adapter

            val etDescription = dialogView.findViewById<android.widget.EditText>(R.id.etDescription)
            val etAmount = dialogView.findViewById<android.widget.EditText>(R.id.etAmount)
            val rgType = dialogView.findViewById<android.widget.RadioGroup>(R.id.rgType)

            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle(getString(R.string.dialog_title_add_transaction))
                .setView(dialogView)
                .setPositiveButton(getString(R.string.action_save)) { _, _ ->
                    val description = etDescription.text.toString().trim()
                    val amountText = etAmount.text.toString().trim()
                    val category = spinnerCategory.selectedItem.toString()
                    val isExpense = rgType.checkedRadioButtonId == R.id.rbExpense

                    if (description.isEmpty() || amountText.isEmpty() || category.isEmpty()) {
                        Toast.makeText(this, getString(R.string.error_empty_fields), Toast.LENGTH_SHORT).show()
                        return@setPositiveButton
                    }

                    val amount = amountText.toDoubleOrNull()
                    if (amount == null || amount <= 0.0) {
                        Toast.makeText(this, getString(R.string.error_invalid_amount), Toast.LENGTH_SHORT).show()
                        return@setPositiveButton
                    }

                    val transaction = TransactionEntity(
                        description = description,
                        amount = amount,
                        date = getCurrentDate(),
                        category = category,
                        isExpense = isExpense
                    )
                    val viewModel: TransactionViewModel by viewModels()
                    viewModel.insert(transaction)

                    Snackbar.make(
                        findViewById(android.R.id.content),
                        getString(R.string.msg_transaction_added),
                        Snackbar.LENGTH_SHORT
                    ).show()
                }
                .setNegativeButton(getString(R.string.action_cancel), null)
                .show()
        }

    }

    private fun getCurrentDate(): String {
        val formatter = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
        return formatter.format(java.util.Date())
    }
}
