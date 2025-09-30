package com.example.myshop3

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.navigation.fragment.findNavController
import com.example.myshop3.databinding.FragmentAddressBinding

class AddressFragment : Fragment() {

    // bikin binding
    private var _binding: FragmentAddressBinding? = null
    private val binding get() = _binding!!

    class AddressFragment : Fragment() {

        // Menggunakan _binding agar bisa di-null-out di onDestroyView
        private var _binding: FragmentAddressBinding? = null

        // Properti ini hanya valid antara onCreateView dan onDestroyView.
        private val binding get() = _binding!!

        override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View { // Mengembalikan View, bukan View?
            _binding = FragmentAddressBinding.inflate(inflater, container, false)
            return binding.root
        }

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)

            with(binding) {
                // Ambil data provinces dari array resources
                val provinces = resources.getStringArray(R.array.provinces)

                // Buat adapter yang mengatur tampilan dari spinner dan menghubungkan data provinces
                val adapterProvinces = ArrayAdapter(
                    requireContext(), // Gunakan requireContext()
                    android.R.layout.simple_spinner_item,
                    provinces
                )

                // Atur tampilan dropdown untuk spinner
                adapterProvinces.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

                // Set adapter untuk spinnerProvinces
                spinnerProvinces.adapter = adapterProvinces

                // Handle button "Selesai" di klik
                btnDone.setOnClickListener {
                    val selectedProvince = spinnerProvinces.selectedItem.toString()

                    // (Opsional) Logging untuk debugging
                    Log.d("AddressFragment", "Selected Province: $selectedProvince")

                    // Kirim data provinsi yang dipilih kembali ke fragment sebelumnya
                    findNavController().previousBackStackEntry?.savedStateHandle?.set(
                        "address",
                        selectedProvince
                    )
                    findNavController().navigateUp() // Kembali ke fragment sebelumnya
                }
            }
        }

        override fun onDestroyView() {
            super.onDestroyView()
            _binding = null // Penting untuk menghindari memory leaks
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // assign binding
        _binding = FragmentAddressBinding.inflate(inflater, container, false)

        // set content view dengan root binding
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // kalo sudah di create viewe nya, kita bisa akses

        with(binding) {
            // ambil data provinces dari array
            val provinces = resources.getStringArray(R.array.provinces)

            //buat adapter yang mengatur tampilan dari spinner dan menghubungkan data provinces
            val adapterProvinces = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, provinces)

            // buat spinner dengan isi data dari array provinces
            adapterProvinces.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

            // set spinnerProvinces adapter dengan adapterProvinces
            spinnerProvinces.adapter = adapterProvinces



            //handle button selesai di klik
            btnDone.setOnClickListener {
                // cari nav controller
                findNavController().apply {  // apply nnilai ke saveStateHandle
                    previousBackStackEntry?.savedStateHandle?.set("address", spinnerProvinces.selectedItem.toString())
                }
                    .navigateUp() // navigateUp() untuk balik lagi
            }
        }
    }

}