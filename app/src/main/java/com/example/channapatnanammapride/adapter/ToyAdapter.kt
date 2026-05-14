package com.example.channapatnanammapride.adapter

import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.model.Toy

class ToyAdapter(private val list: List<Toy>) :
    RecyclerView.Adapter<ToyAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.txtName)
        val price: TextView = view.findViewById(R.id.txtPrice)
        val image: ImageView = view.findViewById(R.id.imgToy)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_toy, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val toy = list[position]
        holder.name.text = toy.name
        holder.price.text = toy.price

        Glide.with(holder.itemView.context)
            .load(toy.image)
            .into(holder.image)
    }
}