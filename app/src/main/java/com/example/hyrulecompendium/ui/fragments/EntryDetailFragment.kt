
package com.example.hyrulecompendium.ui.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.hyrulecompendium.R
import com.example.hyrulecompendium.data.remote.HyruleApi
import com.example.hyrulecompendium.data.remote.RetrofitHelper
import com.example.hyrulecompendium.data.remote.model.EntryDto
import com.example.hyrulecompendium.databinding.FragmentEntryDetailBinding
import com.example.hyrulecompendium.utils.Constants
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import java.io.IOException

class EntryDetailFragment : Fragment() {

    private var _binding: FragmentEntryDetailBinding? = null
    private val binding get() = _binding!!

    private var entryId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
            entryId = it.getInt(ARG_ENTRY_ID)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentEntryDetailBinding.inflate(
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

            btnBack.setOnClickListener {
                requireActivity()
                    .supportFragmentManager
                    .popBackStack()
            }

            btnRetry.setOnClickListener {
                loadEntryDetail()
            }
        }

        loadEntryDetail()
    }

    private fun loadEntryDetail() {

        viewLifecycleOwner.lifecycleScope.launch {

            binding.pbLoading.visibility = View.VISIBLE
            binding.detailContent.visibility = View.GONE
            binding.errorContainer.visibility = View.GONE

            try {

                val api = RetrofitHelper.getRetrofit()
                    .create(HyruleApi::class.java)

                val response = api.getEntryDetail(entryId)

                Log.d(
                    Constants.LOGTAG,
                    response.toString()
                )

                showEntryDetail(response.data)

            } catch (e: CancellationException) {

                throw e

            } catch (e: IOException) {

                Log.e(Constants.LOGTAG, "Network error", e)

                showError(R.string.error_connection)

            } catch (e: Exception) {

                Log.e(Constants.LOGTAG, "Detail error", e)

                showError(R.string.error_loading_detail)

            } finally {

                _binding?.pbLoading?.visibility = View.GONE
            }
        }
    }

    private fun showEntryDetail(entry: EntryDto) {

        binding.apply {

            tvEntryId.text = getString(
                R.string.detail_id,
                entry.id
            )

            tvName.text = entry.name.replaceFirstChar {
                it.uppercase()
            }

            tvCategory.text = entry.category.replaceFirstChar {
                it.uppercase()
            }

            tvDescription.text =
                entry.description.takeIf {
                    it.isNotBlank()
                } ?: getString(R.string.detail_no_description)

            val locations = entry.commonLocations

            if (locations.isNullOrEmpty()) {

                tvLocations.text =
                    getString(R.string.detail_no_locations)

            } else {

                tvLocations.text = locations.joinToString("\n") {
                    getString(R.string.detail_location_item, it)
                }
            }

            Glide.with(this@EntryDetailFragment)
                .load(entry.image)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(ivEntry)

            detailContent.visibility = View.VISIBLE
        }
    }

    private fun showError(message: Int) {

        binding.tvError.text = getString(message)
        binding.errorContainer.visibility = View.VISIBLE
        binding.detailContent.visibility = View.GONE
    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null
    }

    companion object {

        private const val ARG_ENTRY_ID = "entry_id"

        @JvmStatic
        fun newInstance(entryId: Int) =

            EntryDetailFragment().apply {

                arguments = Bundle().apply {
                    putInt(ARG_ENTRY_ID, entryId)
                }
            }
    }
}
