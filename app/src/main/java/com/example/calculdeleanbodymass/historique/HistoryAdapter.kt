package com.example.calculdeleanbodymass.history // Ajuste le package

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.calculdeleanbodymass.databinding.ItemHistoryBinding
import com.example.calculdeleanbodymass.model.HistoryModel
import java.util.Locale

class HistoryAdapter(
    private var list: ArrayList<HistoryModel>,
    private val onDeleteClick: (HistoryModel) -> Unit
) : RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemHistoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.binding.tvItemDate.text = item.date
        holder.binding.tvItemLbm.text = String.format(Locale.getDefault(), "LBM : %.2f kg", item.lbm)
        holder.binding.tvItemDetails.text = "${item.gender} • ${item.weight} kg • ${item.height} cm"
        holder.binding.tvItemStatus.text = "<< ${item.status} >>"


        if (item.status == "Satisfaisant") {
            holder.binding.tvItemStatus.setTextColor(Color.parseColor("#2E7D32"))
        } else {
            holder.binding.tvItemStatus.setTextColor(Color.parseColor("#D32F2F"))
        }

        holder.binding.btnDelete.setOnClickListener {
            onDeleteClick(item)
        }
    }

    override fun getItemCount(): Int = list.size

    fun updateData(newList: ArrayList<HistoryModel>) {
        list = newList
        notifyDataSetChanged()
    }
}