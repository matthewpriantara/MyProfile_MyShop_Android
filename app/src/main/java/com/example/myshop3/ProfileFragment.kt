package com.example.myshop3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.myshop3.ProfileFragmentDirections
import com.example.myshop3.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    // Kunci untuk menerima data dari UpdateProfileFragment
    companion object {
        const val KEY_UPDATED_NAME = "updatedProfileName"
        const val KEY_UPDATED_NIM = "updatedProfileNim"
        const val KEY_UPDATED_ADDRESS = "updatedProfileAddress"
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        with(binding) {
            btnEditProfile.setOnClickListener {

                val action = ProfileFragmentDirections.actionProfileFragmentToUpdateProfileFragment()
                findNavController().navigate(action)
            }

            // Menerima data yang diperbarui dari UpdateProfileFragment
            findNavController().currentBackStackEntry?.savedStateHandle?.let { handle ->
                handle.getLiveData<String>(KEY_UPDATED_NAME)
                    .observe(viewLifecycleOwner) { name ->
                        txtNama.text = name
                    }
                handle.getLiveData<String>(KEY_UPDATED_NIM)
                    .observe(viewLifecycleOwner) { nim ->
                        txtNim.text = nim
                    }
                handle.getLiveData<String>(KEY_UPDATED_ADDRESS)
                    .observe(viewLifecycleOwner) { address ->
                        txtAlamat.text = address
                    }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
