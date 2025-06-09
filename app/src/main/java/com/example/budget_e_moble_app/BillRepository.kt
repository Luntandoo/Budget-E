package com.example.budget_e_moble_app

object BillRepository {
    internal val bills = mutableListOf<Bill>()

    fun addBill(bill: Bill) {
        bills.add(bill)
    }

    fun updateBill(updatedBill: Bill) {
        val index = bills.indexOfFirst { it.id == updatedBill.id }
        if (index != -1) {
            bills[index] = updatedBill
        }
    }

    fun deleteBill(bill: Bill) {
        bills.removeAll { it.id == bill.id }
    }

    fun getUnpaidBills(): List<Bill> = bills.filter { !it.isPaid }

    fun getPaidBills(): List<Bill> = bills.filter { it.isPaid }

    fun getAllBills(): List<Bill> = bills

    fun clearAll() {
        bills.clear()
    }
}
