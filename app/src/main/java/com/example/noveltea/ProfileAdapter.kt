package com.example.noveltea

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProfileAdapter(
    private var items: MutableList<Book>,
    private val onRemove: (Book) -> Unit
) : RecyclerView.Adapter<ProfileAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val root: View = view
        val title: TextView = view.findViewById(R.id.tvTitle)
        val author: TextView = view.findViewById(R.id.tvAuthor)
        val rbMyRating: RatingBar = view.findViewById(R.id.rbMyRating)
        val btnRemove: Button = view.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book_removable, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val b = items[position]
        holder.title.text = b.title
        holder.author.text = b.author

        //load your saved rating for this book
        val ctx = holder.root.context
        val saved = RatingStore.get(ctx, b.id)
        // will be 0 if not rated
        holder.rbMyRating.rating = saved

        holder.btnRemove.setOnClickListener { onRemove(b) }

        // open details
        holder.root.setOnClickListener {
            val i = Intent(ctx, BookDetailsActivity::class.java)
            i.putExtra("book_id", b.id)
            ctx.startActivity(i)
        }
    }

    override fun getItemCount() = items.size

    fun updateData(newItems: List<Book>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}
