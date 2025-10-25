package com.example.noveltea

import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProfileActivity : AppCompatActivity() {

    private val PREFS_NAME = "noveltea_prefs"
    private val KEY_NAME = "display_name"

    private lateinit var rv: RecyclerView
    private lateinit var etSearch: EditText

    // reading list (+ratings, remove)
    private lateinit var profileAdapter: ProfileAdapter
    // books results
    private lateinit var searchAdapter: BookAdapter
    // Data
    private var readingList: List<Book> = emptyList()
    private var allBooks: List<Book> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Header
        findViewById<ImageView>(R.id.ivAvatar)
        val tvName = findViewById<TextView>(R.id.tvProfileName)
        val tvFollowers = findViewById<TextView>(R.id.tvFollowers)
        val tvFollowing = findViewById<TextView>(R.id.tvFollowing)
        val tvReviews = findViewById<TextView>(R.id.tvReviews)
        etSearch = findViewById(R.id.etSearchProfile)

        val name = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_NAME, "Guest") ?: "Guest"
        tvName.text = name.uppercase()

        tvFollowers.text = "Followers 20"
        tvFollowing.text = "Following 35"

        // Data
        allBooks = FakeRepository.getAllBooks()
        readingList = ReadingListStore.getBooks(this)

        // Reviews
        tvReviews.text = "Reviews ${allBooks.count { RatingStore.get(this, it.id) > 0f }}"

        // Recycler
        rv = findViewById(R.id.recyclerReading)
        rv.layoutManager = LinearLayoutManager(this)

        // Adapters
        profileAdapter = ProfileAdapter(readingList.toMutableList()) { book ->
            // Remove from reading list
            ReadingListStore.remove(this, book.id)
            readingList = ReadingListStore.getBooks(this)
            // Reapply filter
            filterList(etSearch.text?.toString().orEmpty())
            android.widget.Toast.makeText(this, "Removed: ${book.title}", android.widget.Toast.LENGTH_SHORT).show()
        }
        // default view
        rv.adapter = profileAdapter

        // Search  all books
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                filterList(s?.toString().orEmpty())
            }
        })

        title = "Profile"
    }

    private fun filterList(query: String) {
        val q = query.trim().lowercase()

        if (q.isEmpty()) {
            // Show reading list with ratings and remove
            if (rv.adapter !== profileAdapter) rv.adapter = profileAdapter
            profileAdapter.updateData(readingList)
        } else {
            // Show all books  results title and author
            val results = allBooks.filter {
                it.title.lowercase().contains(q) || it.author.lowercase().contains(q)
            }
            // Create or refresh the search adapter
            if (!::searchAdapter.isInitialized) {
                searchAdapter = BookAdapter(results) { book ->
                    // open details
                    val i = android.content.Intent(this, BookDetailsActivity::class.java)
                    i.putExtra("book_id", book.id)
                    startActivity(i)
                }
            } else {
                searchAdapter = BookAdapter(results) { book ->
                    val i = android.content.Intent(this, BookDetailsActivity::class.java)
                    i.putExtra("book_id", book.id)
                    startActivity(i)
                }
            }
            if (rv.adapter !== searchAdapter) rv.adapter = searchAdapter
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh data
        allBooks = FakeRepository.getAllBooks()
        readingList = ReadingListStore.getBooks(this)
        findViewById<TextView>(R.id.tvReviews).text =
            "Reviews ${allBooks.count { RatingStore.get(this, it.id) > 0f }}"

        // Reapply current filter text
        filterList(etSearch.text?.toString().orEmpty())
    }
}
