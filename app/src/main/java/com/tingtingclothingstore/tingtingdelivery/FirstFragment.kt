package com.tingtingclothingstore.tingtingdelivery

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.core.widget.doOnTextChanged
import androidx.lifecycle.lifecycleScope
import com.tingtingclothingstore.tingtingdelivery.Adapter.OrderAdapter
import com.tingtingclothingstore.tingtingdelivery.Models.Customer
import com.tingtingclothingstore.tingtingdelivery.Models.Login
import com.tingtingclothingstore.tingtingdelivery.Models.Order
import com.tingtingclothingstore.tingtingdelivery.Models.Sale
import com.tingtingclothingstore.tingtingdelivery.Retrofit.RetrofitClient
import com.tingtingclothingstore.tingtingdelivery.databinding.FragmentFirstBinding
import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null



    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // TODO: Use the ViewModel

    }

    private lateinit var mainActivity: MainActivity

    var Orders: List<Order> = emptyList()

    var Customers: List<Customer> = emptyList()

    var Sales: List<Sale> = emptyList()

    private val OrderHandler = Handler(Looper.getMainLooper())

    private val refreshOrderRunnable = object : Runnable {
        override fun run() {

            fetchOrders()

            //fetchCustomers()

            OrderHandler.postDelayed(
                this,
                5 * 60 * 1000L
            ) // 5 minutes
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
        //return inflater.inflate(R.layout.fragment_customers, container, true)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mainActivity = requireActivity() as MainActivity

        fetchOrders()

        fetchCustomers()

        fetchSales()

        OrderHandler.post(refreshOrderRunnable);

        setClearButtonOnClicked()

        setupSearch()

        setupListViewClick()


    }

    private fun setClearButtonOnClicked(){
        binding.buttonClearText.setOnClickListener( {
            binding.etSearchCustomer.setText("");
        })
    }

    private fun setupSearch() {
        // This is the replacement for setOnQueryTextListener
        binding.etSearchCustomer.doOnTextChanged { text, _, _, _ ->

            val keyword = text.toString().trim().uppercase()

            if(keyword.isEmpty() && keyword.isNotBlank()){
                binding.listviewOrders.adapter = OrderAdapter(requireContext(), Orders)
            }else{
                val orderList: List<Order?> = Orders.filter { it.CUSTOMERNAME.uppercase().contains(keyword) }

                if(!orderList.isNullOrEmpty()){
                    binding.listviewOrders.adapter = OrderAdapter(requireContext(), orderList)
                }else{
                    binding.listviewOrders.adapter = null
                }
            }


        }
    }

    private fun setupListViewClick() {

        binding.listviewOrders.setOnItemClickListener { _, _, position, _ ->

            val selectedOrder = Orders[position]

            showItemDelivery(selectedOrder)

        }
    }

    @SuppressLint("SetTextI18n", "MissingInflatedId")
    private fun showItemDelivery(SelectedOrder: Order) {

        val view = layoutInflater.inflate(R.layout.dialog_delivery, null)

        view.findViewById<EditText>(R.id.etCustomerName).setText(SelectedOrder.CUSTOMERNAME)
        view.findViewById<EditText>(R.id.Code).setText(SelectedOrder.CODE)
        view.findViewById<EditText>(R.id.unit_price).setText(SelectedOrder.UNIT_PRICE.toString())
        view.findViewById<EditText>(R.id.discount).setText(SelectedOrder.DISCOUNT.toString())

        AlertDialog.Builder(requireContext())
            .setTitle("")
            .setView(view)
            .setPositiveButton("Delivered") { _, _ ->

                Log.d("SelectedOrder", SelectedOrder.toString())

                SelectedOrder.DELIVERED_BY = 2

                ItemDelivered(SelectedOrder)

            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    @SuppressLint("SetTextI18n")
    private fun showCustomerDialog(SelectedCustomer: Customer) {

        val view = layoutInflater.inflate(R.layout.dialog_customer, null)

        view.findViewById<EditText>(R.id.etCustomerName).setText(SelectedCustomer.CUSTOMERNAME)
        view.findViewById<EditText>(R.id.etEmail).setText(SelectedCustomer.EMAIL)
        view.findViewById<EditText>(R.id.etMobile).setText(SelectedCustomer.MOBILE)
        view.findViewById<EditText>(R.id.etAddress).setText(SelectedCustomer.ADDRESS)

        AlertDialog.Builder(requireContext())
            .setTitle("")
            .setView(view)
            .setPositiveButton("Update") { _, _ ->

                val etEmail = view.findViewById<EditText>(R.id.etEmail).text.toString()
                val etMobile = view.findViewById<EditText>(R.id.etMobile).text.toString()
                val etAddress = view.findViewById<EditText>(R.id.etAddress).text.toString()

                var customer = Customer(
                    CUSTOMERID = SelectedCustomer.CUSTOMERID,
                    CUSTOMERNAME = SelectedCustomer.CUSTOMERNAME,
                    EMAIL = etEmail,
                    MOBILE = etMobile,
                    ADDRESS = etAddress
                )

                UpdateCustomer(customer)

            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun fetchOrders() {

        lifecycleScope.launch {

            try {

                val response =
                    RetrofitClient.order.getOrders()

                if (response.isSuccessful) {

                    val _orders =  response.body() ?: emptyList()

                    Orders = _orders

                    binding.listviewOrders.adapter = OrderAdapter(requireContext(), Orders);

                    mainActivity.binding.toolbar.title = "${Orders.count()} Orders for delivery"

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
                }

                fetchCustomers()

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }

    private fun fetchCustomers() {

        lifecycleScope.launch {

            try {

                val response =
                    RetrofitClient.customer.getCustomers()

                if (response.isSuccessful) {

                    val _customers =  response.body() ?: emptyList()

                    Customers = _customers

                    //binding.listviewOrders.adapter = CustomerAdapter(requireContext(), Customers);
                }

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }

    private fun fetchSales() {

        lifecycleScope.launch {

            try {

                Log.d("API_TEST", "CALLING API")

                val response = RetrofitClient.sale.getSale()

                Log.d("API_CODE", response.code().toString())

                if (response.isSuccessful) {

                    val _sales = response.body() ?: emptyList()

                    Log.d("API_SIZE", _sales.size.toString())

                    Sales = _sales

                } else {

                    val error = response.errorBody()?.string()

                    Log.e("API_ERROR", "CODE: ${response.code()}")
                    Log.e("API_ERROR", "BODY: $error")
                }

            } catch (e: Exception) {

                Log.e("API_EXCEPTION", "FAILED", e)
            }
        }
    }

    private fun ItemDelivered(itemsale: Order) {

        lifecycleScope.launch {

            try {

                val response = RetrofitClient.delivery.itemDelivered(itemsale.SALEID, itemsale)

                if(response.isSuccessful){
                    //remove item from the list
                    val OrderList = Orders.filter{it.CODE != itemsale.CODE}

                    //reset listvalue
                    binding.listviewOrders.adapter = OrderAdapter(requireContext(), OrderList);

                    // Save customer here
                    Toast.makeText(
                        requireContext(),
                        "Item is delivered: ${itemsale.CODE}",
                        Toast.LENGTH_SHORT
                    ).show()

                    // Access all properties
                    val code = itemsale.CODE
                    val price = itemsale.UNIT_PRICE

                    // Example:
                    Log.d("PRODUCT", """
                    Code: $code
                    Price: $price
                    """.trimIndent())

                    //fetch orders againt to get latest update
                    fetchOrders()
                }

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        OrderHandler.removeCallbacks(refreshOrderRunnable)
    }
}