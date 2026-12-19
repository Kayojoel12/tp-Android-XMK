package com.example.tp_log

import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class Produit(val id: Int, val nom: String, val prix: Double)

class ProduitAdapter(private val onClick: (Produit) -> Unit)
    : ListAdapter<Produit, ProduitAdapter.ProduitHolder>(Comparaison) {

    object Comparaison : DiffUtil.ItemCallback<Produit>() {
        override fun areItemsTheSame(ancien: Produit, nouveau: Produit) = ancien.id == nouveau.id
        override fun areContentsTheSame(ancien: Produit, nouveau: Produit) = ancien == nouveau
    }

    class ProduitHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nom: TextView = view.findViewById(R.id.txtNom)
        val prix: TextView = view.findViewById(R.id.txtPrix)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProduitHolder {
        val vue = LayoutInflater.from(parent.context).inflate(R.layout.item_produit, parent, false)
        return ProduitHolder(vue)
    }

    override fun onBindViewHolder(holder: ProduitHolder, position: Int) {
        val produit = getItem(position)
        holder.nom.text = produit.nom
        holder.prix.text = "${produit.prix.toInt()} DH"
        holder.itemView.setOnClickListener {
            onClick(produit)
        }
    }
}
