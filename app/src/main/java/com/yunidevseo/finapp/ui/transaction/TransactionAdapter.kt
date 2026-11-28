package com.yunidevseo.finapp.ui.transaction

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.yunidevseo.finapp.R
import com.yunidevseo.finapp.data.model.TransactionEntity

class TransactionAdapter(
    private val items: List<TransactionEntity>
) : RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    inner class TransactionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDescription: TextView = view.findViewById(R.id.tvDescription)
        val tvAmount: TextView      = view.findViewById(R.id.tvAmount)
        val tvDate: TextView        = view.findViewById(R.id.tvDate)
        val tvCategory: TextView    = view.findViewById(R.id.tvCategory)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)
        return TransactionViewHolder(view)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val txn = items[position]
        holder.tvDescription.text = txn.description
        holder.tvAmount.text      = (if (txn.isExpense) "-" else "+") +
                String.format("%.2f", txn.amount)
        holder.tvDate.text        = txn.date
        holder.tvCategory.text    = txn.category
    }

    override fun getItemCount(): Int = items.size
}
