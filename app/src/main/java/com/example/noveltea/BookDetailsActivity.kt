package com.example.noveltea

import android.os.Bundle
import android.widget.Button
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BookDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_details)

        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvAuthor = findViewById<TextView>(R.id.tvDetailAuthor)
        val tvDesc = findViewById<TextView>(R.id.tvDetailDesc)
        val btnAdd = findViewById<Button>(R.id.btnAddToList)

        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val btnSaveRating = findViewById<Button>(R.id.btnSaveRating)

        val bookId = intent.getIntExtra("book_id", -1)
        if (bookId == -1) {
            Toast.makeText(this, "Book not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val book = FakeRepository.getBookById(bookId)
        if (book == null) {
            Toast.makeText(this, "Book not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // populate texts
        tvTitle.text = book.title
        tvAuthor.text = "by ${book.author}"
        tvDesc.text = book.description.ifBlank { "No description available." }

        // add to list
        btnAdd.setOnClickListener {
            val ids = ReadingListStore.getIds(this)
            if (book.id in ids) {
                Toast.makeText(this, "Already in your reading list", Toast.LENGTH_SHORT).show()
            } else {
                ReadingListStore.add(this, book.id)
                Toast.makeText(this, "Added: ${book.title}", Toast.LENGTH_SHORT).show()
            }
        }


        // load existing rating
        val saved = RatingStore.get(this, book.id)
        if (saved > 0f) {
            ratingBar.rating = saved
        }

        // save when button clicked
        btnSaveRating.setOnClickListener {
            val value = ratingBar.rating
            RatingStore.set(this, book.id, value)
            Toast.makeText(this, "Saved rating: $value ★", Toast.LENGTH_SHORT).show()
        }
    }
}
