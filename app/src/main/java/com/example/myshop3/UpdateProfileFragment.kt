package com.example.myshop3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.myshop3.databinding.FragmentUpdateProfileBinding

class UpdateProfileFragment : Fragment() {

    private var _binding: FragmentUpdateProfileBinding? = null
    private val binding get() = _binding!!

    companion object {
        const val KEY_SELECTED_ADDRESS = "selectedAddressFromEdit"
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUpdateProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        with(binding) {

            editAlamat.isFocusable = false
            editAlamat.isClickable = true

            editAlamat.setOnClickListener {

                val action = UpdateProfileFragmentDirections.actionUpdateProfileFragmentToEditAddressFragment()
                findNavController().navigate(action)
            }

            btnSimpan.setOnClickListener {
                val nameInput = editNama.text.toString()
                val nimInput = editNim.text.toString()
                val addressInput = editAlamat.text.toString()

                findNavController().previousBackStackEntry?.savedStateHandle?.set(ProfileFragment.KEY_UPDATED_NAME, nameInput)
                findNavController().previousBackStackEntry?.savedStateHandle?.set(ProfileFragment.KEY_UPDATED_NIM, nimInput)
                findNavController().previousBackStackEntry?.savedStateHandle?.set(ProfileFragment.KEY_UPDATED_ADDRESS, addressInput)

                findNavController().popBackStack() // Kembali ke ProfileFragment
            }

            btnBatal.setOnClickListener {
                findNavController().popBackStack() // Kembali ke ProfileFragment tanpa menyimpan
            }

            // Menerima alamat yang dipilih dari EditAddressFragment
            findNavController().currentBackStackEntry?.savedStateHandle?.getLiveData<String>(KEY_SELECTED_ADDRESS)
                ?.observe(viewLifecycleOwner) { selectedAddress ->
                    editAlamat.setText(selectedAddress)
                }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}