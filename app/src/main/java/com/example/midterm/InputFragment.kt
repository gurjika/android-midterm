package com.example.midterm

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.setFragmentResult
import androidx.viewpager2.widget.ViewPager2

class InputFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        super.onViewCreated(view, savedInstanceState)

        val etIncome = view.findViewById<EditText>(R.id.lg_ze_et_income)
        val etExpenses = view.findViewById<EditText>(R.id.lg_ze_et_expenses)
        val btnSave = view.findViewById<Button>(R.id.lg_ze_btn_save)

        btnSave.setOnClickListener {
            val incomeText = etIncome.text.toString()
            val expensesText = etExpenses.text.toString()

            if (incomeText.isEmpty()) {
                etIncome.error = "Please enter income"
                return@setOnClickListener
            }

            if (expensesText.isEmpty()) {
                etExpenses.error = "Please enter expenses"
                return@setOnClickListener
            }

            val income = incomeText.toDoubleOrNull()
            if (income == null) {
                etIncome.error = "Please enter a valid number"
                return@setOnClickListener
            }

            val expenses = expensesText.toDoubleOrNull()
            if (expenses == null) {
                etExpenses.error = "Please enter a valid number"
                return@setOnClickListener
            }

            val bundle = Bundle()
            bundle.putDouble("income", income)
            bundle.putDouble("expenses", expenses)
            setFragmentResult("inputData", bundle)

            val viewPager = requireActivity().findViewById<ViewPager2>(R.id.lg_ze_viewpager)
            viewPager.currentItem = 1
        }
    }

}