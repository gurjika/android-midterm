package com.example.midterm

// K = (Luka = 4 letters + Gurjidze = 8 letters) / Birth Day (2) = 6.0
class WealthManager {

    val k = 6.0

    fun calculateSavings(income: Double, expenses: Double): Double {
        return (income - expenses) * k
    }

    fun calculateNet(income: Double, expenses: Double): Double {
        return income - expenses
    }
}
