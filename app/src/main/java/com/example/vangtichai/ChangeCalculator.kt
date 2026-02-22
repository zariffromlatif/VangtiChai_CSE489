package com.example.vangtichai

object ChangeCalculator {
    private val notes = intArrayOf(500, 100, 50, 20, 10, 5, 2, 1)

    fun calculate(amount: Int): Map<Int, Int> {
        var remaining = amount.coerceAtLeast(0)
        val result = linkedMapOf<Int, Int>() // keeps order

        for (n in notes) {
            val count = remaining / n
            result[n] = count
            remaining %= n
        }
        return result
    }
}