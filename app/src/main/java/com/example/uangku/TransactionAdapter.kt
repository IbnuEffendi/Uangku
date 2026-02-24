package com.example.uangku

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class TransactionAdapter(private val transactions: MutableList<Transaction>) :
    RecyclerView.Adapter<TransactionAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvType: TextView = itemView.findViewById(R.id.tvType)
        val tvAmount: TextView = itemView.findViewById(R.id.tvAmount)
        val cardItem: CardView = itemView.findViewById(R.id.cardItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val transaction = transactions[position]
        val formatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        val formattedAmount = formatter.format(transaction.amount)

        holder.tvType.text = transaction.type
        holder.tvAmount.text = formattedAmount

        if (transaction.type == "Pemasukan") {
            holder.tvType.setTextColor(holder.itemView.context.getColor(R.color.primary))
            holder.tvAmount.setTextColor(holder.itemView.context.getColor(R.color.primary))
        } else {
            holder.tvType.setTextColor(holder.itemView.context.getColor(R.color.expense_red))
            holder.tvAmount.setTextColor(holder.itemView.context.getColor(R.color.expense_red))
        }
    }

    override fun getItemCount(): Int = transactions.size
}
