
package com.example.hyrulecompendium.ui.adapters

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.hyrulecompendium.data.remote.model.EntryDto
import com.example.hyrulecompendium.databinding.ItemEntryBinding

class EntriesViewHolder(
    private val binding: ItemEntryBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(entry: EntryDto) {

        binding.apply {

            tvName.text = entry.name.replaceFirstChar {
                it.uppercase()
            }

            Glide.with(root.context)
                .load(entry.image)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(ivEntry)
        }
    }
}
