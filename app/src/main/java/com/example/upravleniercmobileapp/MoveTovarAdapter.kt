package com.example.upravleniercmobileapp

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.upravleniercmobileapp.DTO.MoveTovarDTO

class MoveTovarAdapter(private val onItemClicked: (MoveTovarDTO) -> Unit) : RecyclerView.Adapter<MoveTovarAdapter.ViewHolder>() {

    private val items = mutableListOf<MoveTovarDTO>()

    fun submitList(list: List<MoveTovarDTO>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    class ViewHolder(view: android.view.View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvInfo: TextView = view.findViewById(R.id.tvInfo)
        val tvAmountCell: TextView = view.findViewById(R.id.tvAmountAndCell)
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.item_tovar, viewGroup, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        val item = items[position]
        viewHolder.tvName.text = item.name
        viewHolder.tvInfo.text = "${item.category} - ${item.manufacturer} - ${item.batchNumber}"
        viewHolder.tvAmountCell.text = "${item.amount} ${item.units} ячейка ${item.cellNumber}"
        viewHolder.itemView.setOnClickListener {
            onItemClicked(items[viewHolder.bindingAdapterPosition])
        }
    }

    override fun getItemCount() = items.size
}