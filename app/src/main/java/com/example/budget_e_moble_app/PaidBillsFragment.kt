package com.example.budget_e_moble_app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PaidBillsFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: BillAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_paid_bills, container, false)

        recyclerView = view.findViewById(R.id.recyclerPaidBills)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Fetch only paid bills
        val paidBills = BillRepository.bills.filter { it.isPaid }.toMutableList()

        // Setup the adapter with empty click listeners since it's only for viewing paid bills
        adapter = BillAdapter(paidBills,
            onPayClicked = {},         // No action needed for paid bills
            onSnoozeClicked = {}      // No action needed for paid bills
        )

        recyclerView.adapter = adapter
        return view
    }
}
