package com.example.midterm

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.setFragmentResultListener

class AnalyticsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_analytics, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        super.onViewCreated(view, savedInstanceState)

        val tvIncome = view.findViewById<TextView>(R.id.lg_ze_tv_income)
        val tvExpenses = view.findViewById<TextView>(R.id.lg_ze_tv_expenses)
        val tvNet = view.findViewById<TextView>(R.id.lg_ze_tv_net)
        val tvK = view.findViewById<TextView>(R.id.lg_ze_tv_k)
        val tvSavings = view.findViewById<TextView>(R.id.lg_ze_tv_savings)

        val wealthManager = WealthManager()

        setFragmentResultListener("inputData") { _, bundle ->
            val income = bundle.getDouble("income")
            val expenses = bundle.getDouble("expenses")

            val net = wealthManager.calculateNet(income, expenses)
            val savings = wealthManager.calculateSavings(income, expenses)

            tvIncome.text = "Income: " + String.format("%.2f", income)
            tvExpenses.text = "Expenses: " + String.format("%.2f", expenses)
            tvNet.text = "Net (Income - Expenses): " + String.format("%.2f", net)
            tvK.text = "K coefficient: " + wealthManager.k
            tvSavings.text = "Final Savings: " + String.format("%.2f", savings)
        }
    }

}