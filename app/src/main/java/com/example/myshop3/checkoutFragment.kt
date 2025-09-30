package com.example.myshop3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.myshop3.databinding.FragmentCheckoutBinding
import kotlin.with

/**
 * A simple [Fragment] subclass.
 * Use the [checkoutFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class checkoutFragment : Fragment() {

    private var _binding: FragmentCheckoutBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentCheckoutBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding) {
            val args: checkoutFragmentArgs by navArgs()
            var productName = args.productName

            txtProductName.text = productName


            edtAddress.setOnClickListener {
                var action = checkoutFragmentDirections.actionCheckoutFragmentToAddressFragment()
                findNavController().navigate(action)
            }


            // ambil data yang sudah di set di address fragment
            findNavController()
                .currentBackStackEntry
                ?.savedStateHandle
                ?.let { handle ->
                    handle.getLiveData<String>("address") // ambil data dengan key address
                        .observe(viewLifecycleOwner) { res ->
                            edtAddress.setText(res)
                        }
                }

            btnDone.setOnClickListener {
                findNavController().navigateUp()
            }

        }
    }

}