package com.example.vangtichai

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var amount = 0

    private lateinit var tvAmount: TextView
    private lateinit var tvCount500: TextView
    private lateinit var tvCount100: TextView
    private lateinit var tvCount50: TextView
    private lateinit var tvCount20: TextView
    private lateinit var tvCount10: TextView
    private lateinit var tvCount5: TextView
    private lateinit var tvCount2: TextView
    private lateinit var tvCount1: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvAmount = findViewById(R.id.tvAmount)

        tvCount500 = findViewById(R.id.tvCount500)
        tvCount100 = findViewById(R.id.tvCount100)
        tvCount50  = findViewById(R.id.tvCount50)
        tvCount20  = findViewById(R.id.tvCount20)
        tvCount10  = findViewById(R.id.tvCount10)
        tvCount5   = findViewById(R.id.tvCount5)
        tvCount2   = findViewById(R.id.tvCount2)
        tvCount1   = findViewById(R.id.tvCount1)

        // restore after rotation
        amount = savedInstanceState?.getInt(KEY_AMOUNT) ?: 0
        render()

        val map = listOf(
            R.id.btn0 to 0,
            R.id.btn1 to 1,
            R.id.btn2 to 2,
            R.id.btn3 to 3,
            R.id.btn4 to 4,
            R.id.btn5 to 5,
            R.id.btn6 to 6,
            R.id.btn7 to 7,
            R.id.btn8 to 8,
            R.id.btn9 to 9
        )

        for ((id, digit) in map) {
            findViewById<Button>(id).setOnClickListener { appendDigit(digit) }
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            amount = 0
            render()
        }
    }

    private fun appendDigit(digit: Int) {
        val newVal = amount.toLong() * 10L + digit.toLong()
        if (newVal <= Int.MAX_VALUE) amount = newVal.toInt()
        render()
    }

    private fun render() {
        tvAmount.text = amount.toString()

        val change = ChangeCalculator.calculate(amount)
        tvCount500.text = change[500].toString()
        tvCount100.text = change[100].toString()
        tvCount50.text  = change[50].toString()
        tvCount20.text  = change[20].toString()
        tvCount10.text  = change[10].toString()
        tvCount5.text   = change[5].toString()
        tvCount2.text   = change[2].toString()
        tvCount1.text   = change[1].toString()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_AMOUNT, amount)
    }

    companion object {
        private const val KEY_AMOUNT = "amount"
    }
}