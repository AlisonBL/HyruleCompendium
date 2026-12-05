
package com.example.hyrulecompendium.ui.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.hyrulecompendium.R
import com.example.hyrulecompendium.data.remote.HyruleApi
import com.example.hyrulecompendium.data.remote.RetrofitHelper
import com.example.hyrulecompendium.databinding.FragmentEntriesBinding
import com.example.hyrulecompendium.ui.adapters.EntriesAdapter
import com.example.hyrulecompendium.utils.Constants
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import java.io.IOException

class EntriesFragment : Fragment() {

    private var _binding: FragmentEntriesBinding? = null
    private val binding get() = _binding!!

    private var category: String = Constants.CREATURES

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
            category = it.getString(ARG_CATEGORY)
                ?: Constants.CREATURES
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentEntriesBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        binding.apply {

            tvCategory.text = getString(
                when (category) {
                    Constants.CREATURES -> R.string.category_creatures
                    Constants.EQUIPMENT -> R.string.category_equipment
                    Constants.MATERIALS -> R.string.category_materials
                    Constants.MONSTERS -> R.string.category_monsters
                    Constants.TREASURE -> R.string.category_treasure
                    else -> R.string.entries_title
                }
            )

            rvEntries.layoutManager = GridLayoutManager(
                requireContext(),
                2
            )

            btnBack.setOnClickListener {
                requireActivity()
                    .supportFragmentManager
                    .popBackStack()
            }

            btnRetry.setOnClickListener {
                loadEntries()
            }
        }

        loadEntries()
    }

    private fun loadEntries() {

        viewLifecycleOwner.lifecycleScope.launch {

            binding.pbLoading.visibility = View.VISIBLE
            binding.rvEntries.visibility = View.GONE
            binding.errorContainer.visibility = View.GONE

            try {

                val api = RetrofitHelper.getRetrofit()
                    .create(HyruleApi::class.java)

                val response = api.getCategory(category)

                Log.d(
                    Constants.LOGTAG,
                    "Category: $category, entries: ${response.data.size}"
                )

                if (response.data.isEmpty()) {

                    showError(R.string.entries_empty)

                } else {

                    val adapter = EntriesAdapter(response.data) {
                            selectedEntry ->

                        openEntryDetail(selectedEntry.id)
                    }

                    binding.rvEntries.adapter = adapter
                    binding.rvEntries.visibility = View.VISIBLE
                }

            } catch (e: CancellationException) {

                throw e

            } catch (e: IOException) {

                Log.e(Constants.LOGTAG, "Network error", e)

                showError(R.string.error_connection)

            } catch (e: Exception) {

                Log.e(Constants.LOGTAG, "API error", e)

                showError(R.string.error_loading_entries)

            } finally {

                _binding?.pbLoading?.visibility = View.GONE
            }
        }
    }

    private fun openEntryDetail(entryId: Int) {

        requireActivity().supportFragmentManager
            .beginTransaction()
            .replace(
                R.id.fragment_container,
                EntryDetailFragment.newInstance(entryId)
            )
            .addToBackStack(null)
            .commit()
    }

    private fun showError(message: Int) {

        binding.tvError.text = getString(message)
        binding.errorContainer.visibility = View.VISIBLE
        binding.rvEntries.visibility = View.GONE
    }

    override fun onDestroyView() {

        binding.rvEntries.adapter = null

        super.onDestroyView()

        _binding = null
    }

    companion object {

        private const val ARG_CATEGORY = "category"

        @JvmStatic
        fun newInstance(category: String) =

            EntriesFragment().apply {

                arguments = Bundle().apply {
                    putString(ARG_CATEGORY, category)
                }
            }
    }
}
