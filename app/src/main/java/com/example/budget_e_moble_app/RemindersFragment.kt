package com.example.budget_e_moble_app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RemindersFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var emptyTextView: TextView
    private lateinit var adapter: BillAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_reminders, container, false)

        recyclerView = view.findViewById(R.id.recyclerReminders)
        emptyTextView = view.findViewById(R.id.textNoReminders)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Filter and convert to mutable
        val unpaidBills = BillRepository.bills.filter { !it.isPaid }.toMutableList()

        // Show "No reminders" if list is empty
        emptyTextView.visibility = if (unpaidBills.isEmpty()) View.VISIBLE else View.GONE

        // Pass required callbacks
        adapter = BillAdapter(
            unpaidBills,
            onPayClicked = { bill ->
                bill.isPaid = true
                adapter.notifyDataSetChanged()
            },
            onSnoozeClicked = { bill ->
                // Example snooze logic
                Toast.makeText(requireContext(), "Snoozed ${bill.title}", Toast.LENGTH_SHORT).show()
            }
        )

        recyclerView.adapter = adapter
        return view
    }
}
