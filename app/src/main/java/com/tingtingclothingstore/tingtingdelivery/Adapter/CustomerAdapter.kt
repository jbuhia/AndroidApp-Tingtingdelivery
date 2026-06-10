package com.tingtingclothingstore.tingtingdelivery.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.tingtingclothingstore.tingtingdelivery.Models.Customer
import com.tingtingclothingstore.tingtingdelivery.R

class CustomerAdapter(context: Context, private val customers: List<Customer?>) :
    ArrayAdapter<Customer>(context, 0, customers) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val rowView = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.textview_customer, parent, false)

        val customer = customers[position]

        rowView.findViewById<TextView>(R.id.CUSTOMERNAME).text = customer?.CUSTOMERNAME
        rowView.findViewById<TextView>(R.id.EMAIL).text = customer?.EMAIL
        rowView.findViewById<TextView>(R.id.MOBILE).text = customer?.MOBILE.toString()
        rowView.findViewById<TextView>(R.id.ADDRESS).text = customer?.ADDRESS

        return rowView
    }
}