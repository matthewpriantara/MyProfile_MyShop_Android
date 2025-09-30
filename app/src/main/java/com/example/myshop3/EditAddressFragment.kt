package com.example.myshop3

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.navigation.fragment.findNavController
import com.example.myshop3.databinding.FragmentEditAddressBinding

class EditAddressFragment : Fragment() {

    private var _binding: FragmentEditAddressBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditAddressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Ambil array string 'provinces' dari strings.xml
        val provincesArray: Array<String> = resources.getStringArray(R.array.provinces)

        // ArrayAdapter menggunakan array dari resources
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            provincesArray
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.edtProvinces.adapter = adapter

        binding.btnDone.setOnClickListener {
            val selectedProvince = binding.edtProvinces.selectedItem.toString()

            Log.d("EditAddressFragment", "Selected Province: $selectedProvince")

            findNavController().previousBackStackEntry?.savedStateHandle?.set(
                UpdateProfileFragment.KEY_SELECTED_ADDRESS,
                selectedProvince
            )
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

