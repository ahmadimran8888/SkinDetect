package com.example.dermascan.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.dermascan.data.model.ScanResult
import com.example.dermascan.databinding.ItemScanHistoryBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HistoryAdapter(private val onItemClick: (ScanResult) -> Unit) :
    ListAdapter<ScanResult, HistoryAdapter.HistoryViewHolder>(DiffCallback) {

    class HistoryViewHolder(val binding: ItemScanHistoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemScanHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val current = getItem(position)
        holder.binding.tvDisease.text = current.diseaseName
        holder.binding.tvDate.text = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date(current.timestamp))
        
        Glide.with(holder.itemView.context)
            .load(current.imageUri)
            .centerCrop()
            .into(holder.binding.ivThumbnail)

        holder.itemView.setOnClickListener { onItemClick(current) }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<ScanResult>() {
        override fun areItemsTheSame(oldItem: ScanResult, newItem: ScanResult): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: ScanResult, newItem: ScanResult): Boolean = oldItem == newItem
    }
}
