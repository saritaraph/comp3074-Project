package com.example.noveltea

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {

    private val PREFS_NAME = "noveltea_prefs"
    private val KEY_NAME = "display_name"

    private lateinit var btnLogin: Button
    private lateinit var btnProfile: ImageButton
    private lateinit var etSearch: EditText
    private lateinit var recycler: RecyclerView

    private fun currentName(): String? =
        getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_NAME, null)

    private fun refreshLoginButton() {
        btnLogin.text = if (currentName().isNullOrBlank()) "Login" else "Logout"
    }

    private fun logout() {
        getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().remove(KEY_NAME).apply()
        android.widget.Toast.makeText(this, "Logged out", android.widget.Toast.LENGTH_SHORT).show()
        refreshLoginButton()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        btnLogin = findViewById(R.id.btnLogin)
        btnProfile = findViewById(R.id.btnProfile)
        etSearch = findViewById(R.id.etSearchHome)
        recycler = findViewById(R.id.recyclerBooks)

        // Login button
        refreshLoginButton()
        btnLogin.setOnClickListener {
            if (currentName().isNullOrBlank()) {
                startActivity(Intent(this, MainActivity::class.java))
            } else {
                logout()
            }
        }

        // Profile button
        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // Recycler as a 2-column grid
        val all = FakeRepository.getAllBooks()
        recycler.layoutManager = GridLayoutManager(this, 2)
        recycler.adapter = BookAdapter(all) { book ->
            startActivity(Intent(this, BookDetailsActivity::class.java).putExtra("book_id", book.id))
        }

        // Search as you type
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val q = s?.toString()?.trim().orEmpty().lowercase()
                val filtered = all.filter {
                    it.title.lowercase().contains(q) || it.author.lowercase().contains(q)
                }
                recycler.adapter = BookAdapter(filtered) { book ->
                    startActivity(Intent(this@HomeActivity, BookDetailsActivity::class.java).putExtra("book_id", book.id))
                }
            }
        })
    }

    override fun onResume() {
        super.onResume()
        refreshLoginButton()
    }
}
