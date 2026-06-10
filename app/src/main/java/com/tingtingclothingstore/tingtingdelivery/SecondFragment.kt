package com.tingtingclothingstore.tingtingdelivery

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.tingtingclothingstore.tingtingdelivery.Adapter.CustomerAdapter
import com.tingtingclothingstore.tingtingdelivery.Models.Customer
import com.tingtingclothingstore.tingtingdelivery.Models.Order
import com.tingtingclothingstore.tingtingdelivery.Retrofit.RetrofitClient
import com.tingtingclothingstore.tingtingdelivery.databinding.FragmentSecondBinding
import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass as the second destination in the navigation.
 */
class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    private lateinit var mainActivity: MainActivity

    var Customers: List<Customer> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mainActivity = requireActivity() as MainActivity

        mainActivity.hideFabCustomer()

        fetchCustomers()

        setupListViewClick()
    }

    private fun setupListViewClick() {

        binding.listviewCustomers.setOnItemClickListener { _, _, position, _ ->

            val selectedCustomer = Customers[position]

            showSelectedCustomer(selectedCustomer)

        }
    }

    @SuppressLint("SetTextI18n", "MissingInflatedId")
    private fun showSelectedCustomer(SelectedCustomer: Customer) {

        val view = layoutInflater.inflate(R.layout.dialog_customer, null)

        view.findViewById<TextView>(R.id.etCustomerName).setText(SelectedCustomer.CUSTOMERNAME)
        view.findViewById<TextView>(R.id.etEmail).setText(SelectedCustomer.EMAIL)
        view.findViewById<TextView>(R.id.etMobile).setText(SelectedCustomer.MOBILE)
        view.findViewById<EditText>(R.id.etAddress).setText(SelectedCustomer.ADDRESS)

        AlertDialog.Builder(requireContext())
            .setTitle("")
            .setView(view)
            .setPositiveButton("Update") { _, _ ->

                Log.d("Selected Customer", SelectedCustomer.toString())

                SelectedCustomer.ADDRESS = view.findViewById<EditText>(R.id.etAddress).text.toString()
                UpdateCustomer(SelectedCustomer)

            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun fetchCustomers() {

        lifecycleScope.launch {

            try {

                val response =
                    RetrofitClient.customer.getCustomers()

                if (response.isSuccessful) {

                    val _customers =  response.body() ?: emptyList()

                    Customers = _customers

                    binding.listviewCustomers.adapter = CustomerAdapter(requireContext(), Customers);
                }

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }

    private fun UpdateCustomer(SelectedCustomer: Customer) {

        lifecycleScope.launch {

            try {

                val response = RetrofitClient.customer.updateCustomer(SelectedCustomer.CUSTOMERID, SelectedCustomer)

                if(response.isSuccessful){
                    // Save customer here
                    Toast.makeText(
                        requireContext(),
                        "Updated: ${SelectedCustomer.CUSTOMERNAME}",
                        Toast.LENGTH_SHORT
                    ).show()

                    // Access all properties
                    val CUSTOMERNAME = SelectedCustomer.CUSTOMERNAME
                    val EMAIL = SelectedCustomer.EMAIL
                    val MOBILE = SelectedCustomer.MOBILE
                    val ADDRESS = SelectedCustomer.ADDRESS

                    // Example:
                    Log.d("PRODUCT", """
                    CUSTOMERNAME: $CUSTOMERNAME
                    EMAIL: $EMAIL
                    MOBILE: $MOBILE
                    ADDREESS: $ADDRESS
                    """.trimIndent())

                    //update customer items
                    fetchCustomers()
                }

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        mainActivity.showFabCustomer()
    }
}