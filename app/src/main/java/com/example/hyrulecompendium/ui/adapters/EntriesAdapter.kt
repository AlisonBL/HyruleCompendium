
package com.example.hyrulecompendium.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.hyrulecompendium.data.remote.model.EntryDto
import com.example.hyrulecompendium.databinding.ItemEntryBinding

class EntriesAdapter(
    private val entries: List<EntryDto>,
    private val onEntryClick: (EntryDto) -> Unit
) : RecyclerView.Adapter<EntriesViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): EntriesViewHolder {

        val binding = ItemEntryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return EntriesViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: EntriesViewHolder,
        position: Int
    ) {

        val entry = entries[position]

        holder.bind(entry)

        holder.itemView.setOnClickListener {
            onEntryClick(entry)
        }
    }

    override fun getItemCount(): Int = entries.size
}
