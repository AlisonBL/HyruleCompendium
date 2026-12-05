
package com.example.hyrulecompendium.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.hyrulecompendium.R
import com.example.hyrulecompendium.databinding.FragmentHomeBinding
import com.example.hyrulecompendium.utils.Constants

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(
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

            btnCreatures.setOnClickListener {
                openCategory(Constants.CREATURES)
            }

            btnEquipment.setOnClickListener {
                openCategory(Constants.EQUIPMENT)
            }

            btnMaterials.setOnClickListener {
                openCategory(Constants.MATERIALS)
            }

            btnMonsters.setOnClickListener {
                openCategory(Constants.MONSTERS)
            }

            btnTreasure.setOnClickListener {
                openCategory(Constants.TREASURE)
            }
        }
    }

    private fun openCategory(category: String) {

        requireActivity().supportFragmentManager
            .beginTransaction()
            .replace(
                R.id.fragment_container,
                EntriesFragment.newInstance(category)
            )
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null
    }
}
