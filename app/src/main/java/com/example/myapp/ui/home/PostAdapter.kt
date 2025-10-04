package com.example.myapp.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapp.data.local.entities.PostEntity
import com.example.myapp.databinding.ItemPostBinding

class PostAdapter(
    private var list: List<PostEntity> = emptyList(),
    private val onItemClick: (PostEntity) -> Unit
) : RecyclerView.Adapter<PostAdapter.VH>() {

    fun setItems(items: List<PostEntity>) {
        list = items
        notifyDataSetChanged()
    }

    inner class VH(private val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: PostEntity) {
            binding.tvTitle.text = item.title
            binding.tvBody.text = item.body
            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size
}
