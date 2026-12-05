
package com.example.hyrulecompendium.ui.fragments

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.hyrulecompendium.R
import com.example.hyrulecompendium.databinding.FragmentLoginBinding
import com.example.hyrulecompendium.utils.Constants

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentLoginBinding.inflate(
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

            btnLogin.setOnClickListener {
                if (validateCredentials()) {
                    openHome()
                }
            }
        }
    }

    private fun validateCredentials(): Boolean {

        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()

        binding.etEmail.error = null
        binding.etPassword.error = null

        var isValid = true

        if (email.isEmpty()) {

            binding.etEmail.error =
                getString(R.string.error_email_required)

            isValid = false

        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

            binding.etEmail.error =
                getString(R.string.error_email_invalid)

            isValid = false
        }

        if (password.isEmpty()) {

            binding.etPassword.error =
                getString(R.string.error_password_required)

            isValid = false
        }

        if (!isValid) {
            return false
        }

        if (email != Constants.LOGIN_EMAIL ||
            password != Constants.LOGIN_PASSWORD
        ) {

            binding.etPassword.error =
                getString(R.string.error_invalid_credentials)

            return false
        }

        return true
    }

    private fun openHome() {

        requireActivity().supportFragmentManager
            .beginTransaction()
            .replace(
                R.id.fragment_container,
                HomeFragment()
            )
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

