package com.example.noveltea

import android.content.Context

object RatingStore {
    private const val PREFS = "noveltea_prefs"

    private fun keyFor(bookId: Int) = "rating_$bookId"

    fun set(context: Context, bookId: Int, rating: Float) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putFloat(keyFor(bookId), rating)
            .apply()
    }

    fun get(context: Context, bookId: Int): Float {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getFloat(keyFor(bookId), 0f) // default: not rated
    }
}
