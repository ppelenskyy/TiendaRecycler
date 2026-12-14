package com.example.tiendarecycler.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tiendarecycler.databinding.ItemProductBinding
import com.example.tiendarecycler.model.Product
import com.google.android.material.snackbar.Snackbar
import com.squareup.picasso.Picasso

// Encargada de renderizar los elementos de la lista.
class ProductAdapter(var list: List<Product>, var context: Context) : RecyclerView.Adapter<ProductAdapter.MyHolder>() {
    // El patron la plantilla de como se pinta una fila.
    inner class MyHolder(var binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyHolder {
        val binding: ItemProductBinding = ItemProductBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MyHolder,
        position: Int
    ) {
        val product = list[position]
        holder.binding.titleProduct.text = product.title
        Picasso.get().load(product.thumbnail)
            .placeholder(android.R.drawable.ic_menu_upload)
            .into(holder.binding.imageProduct)
        holder.binding.btnDetail.setOnClickListener {
            Snackbar.make(holder.binding.root, "El precio es : ${product.price} €", Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

}