package com.spendledger.tracker

import android.content.Context

object ExpensePrefs {
    private const val PREFS_NAME = "spendledger_prefs"
    private const val KEY_CURRENCY = "currency_symbol"
    private const val KEY_MONTHLY_SALARY = "monthly_net_salary"

    val CURRENCIES = listOf("RM", "$", "€", "£", "S$", "¥")

    fun getCurrency(context: Context): String =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_CURRENCY, "RM") ?: "RM"

    fun setCurrency(context: Context, symbol: String) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_CURRENCY, symbol)
            .apply()
    }

    fun getMonthlySalary(context: Context): Double {
        val raw = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_MONTHLY_SALARY, "0") ?: "0"
        return raw.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
    }

    fun setMonthlySalary(context: Context, amount: Double) {
        val safe = amount.coerceAtLeast(0.0)
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_MONTHLY_SALARY, safe.toString())
            .apply()
    }
}
