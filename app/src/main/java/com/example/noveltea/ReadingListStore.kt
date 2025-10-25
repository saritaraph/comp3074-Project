package com.example.noveltea

import android.content.Context

object ReadingListStore {
    private const val PREFS = "noveltea_prefs"
    private const val KEY_LIST = "reading_list_ids"

    fun add(context: Context, bookId: Int) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val current = prefs.getStringSet(KEY_LIST, emptySet())?.toMutableSet() ?: mutableSetOf()
        current.add(bookId.toString())
        prefs.edit().putStringSet(KEY_LIST, current).apply()
    }

    fun remove(context: Context, bookId: Int) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val current = prefs.getStringSet(KEY_LIST, emptySet())?.toMutableSet() ?: mutableSetOf()
        current.remove(bookId.toString())
        prefs.edit().putStringSet(KEY_LIST, current).apply()
    }

    fun getIds(context: Context): Set<Int> {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val set = prefs.getStringSet(KEY_LIST, emptySet()) ?: emptySet()
        return set.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun getBooks(context: Context): List<Book> {
        val ids = getIds(context)
        return FakeRepository.getAllBooks().filter { it.id in ids }
    }
}
