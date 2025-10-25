package com.example.noveltea

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SearchActivity : AppCompatActivity() {

    private lateinit var rv: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        val et = findViewById<EditText>(R.id.etSearch)
        rv = findViewById(R.id.recyclerSearch)
        rv.layoutManager = LinearLayoutManager(this)

        showResults(FakeRepository.getAllBooks())

        // filter as you type
        et.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val q = s?.toString()?.trim().orEmpty().lowercase()
                val filtered = FakeRepository.getAllBooks().filter {
                    it.title.lowercase().contains(q) || it.author.lowercase().contains(q)
                }
                showResults(filtered)
            }
        })
    }

    private fun showResults(list: List<Book>) {
        rv.adapter = BookAdapter(list) { book ->
            val i = Intent(this, BookDetailsActivity::class.java)
            i.putExtra("book_id", book.id)
            startActivity(i)
        }
    }
}
