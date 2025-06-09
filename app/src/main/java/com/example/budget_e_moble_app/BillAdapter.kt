package com.example.budget_e_moble_app

import android.app.AlertDialog
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class BillAdapter(
    private var billList: MutableList<Bill>,
    private val onPayClicked: (Bill) -> Unit,
    private val onSnoozeClicked: (Bill) -> Unit
) : RecyclerView.Adapter<BillAdapter.BillViewHolder>() {

    inner class BillViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.textTitle)
        val amount: TextView = itemView.findViewById(R.id.textAmount)
        val date: TextView = itemView.findViewById(R.id.textDate)
        val payNowBtn: Button = itemView.findViewById(R.id.btnPayNow)
        val snoozeBtn: Button = itemView.findViewById(R.id.btnSnooze)
        val editBtn: Button = itemView.findViewById(R.id.btnEdit)
        val deleteBtn: Button = itemView.findViewById(R.id.btnDelete)
        val paidStatus: TextView = itemView.findViewById(R.id.textStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BillViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_reminder, parent, false)
        return BillViewHolder(view)
    }

    override fun onBindViewHolder(holder: BillViewHolder, position: Int) {
        val bill = billList[position]
        holder.title.text = bill.title
        holder.amount.text = "R${bill.amount}"
        holder.date.text = bill.date

        if (bill.isPaid) {
            holder.payNowBtn.visibility = View.GONE
            holder.snoozeBtn.visibility = View.GONE
            holder.paidStatus.visibility = View.VISIBLE
            holder.paidStatus.text = "Paid"
        } else {
            holder.payNowBtn.visibility = View.VISIBLE
            holder.snoozeBtn.visibility = View.VISIBLE
            holder.paidStatus.visibility = View.GONE
        }

        holder.payNowBtn.setOnClickListener { onPayClicked(bill) }
        holder.snoozeBtn.setOnClickListener { onSnoozeClicked(bill) }

        holder.editBtn.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, EditBillActivity::class.java)
            intent.putExtra("bill_id", bill.id)
            context.startActivity(intent)
        }

        holder.deleteBtn.setOnClickListener {
            val context = holder.itemView.context
            AlertDialog.Builder(context)
                .setTitle("Delete Bill")
                .setMessage("Are you sure you want to delete ${bill.title}?")
                .setPositiveButton("Yes") { _, _ ->
                    BillRepository.deleteBill(bill)
                    billList.removeAt(position)
                    notifyItemRemoved(position)
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    override fun getItemCount(): Int = billList.size

    fun updateList(newList: MutableList<Bill>) {
        billList = newList
        notifyDataSetChanged()
    }
}
