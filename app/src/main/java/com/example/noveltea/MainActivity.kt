package com.example.noveltea

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.content.Context

class MainActivity : AppCompatActivity() {

    private val PREFS_NAME = "noveltea_prefs"
    private val KEY_NAME = "display_name"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val btnGreet = findViewById<Button>(R.id.btnGreet)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val savedName = prefs.getString(KEY_NAME, null)
        if (!savedName.isNullOrBlank()) {
            etName.setText(savedName)
        }

        btnGreet.setOnClickListener {
            val name = etName.text.toString().trim()
            if (name.isEmpty()) {
                return@setOnClickListener
            }
            // save
            prefs.edit().putString(KEY_NAME, name).apply()
            finish()
        }
    }
}
