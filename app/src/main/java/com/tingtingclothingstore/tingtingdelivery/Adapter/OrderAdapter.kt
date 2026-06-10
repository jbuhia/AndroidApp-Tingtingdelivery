package com.tingtingclothingstore.tingtingdelivery.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.tingtingclothingstore.tingtingdelivery.Models.Order
import com.tingtingclothingstore.tingtingdelivery.R

class OrderAdapter(context: Context, private val Orders: List<Order?>) :
    ArrayAdapter<Order>(context, 0, Orders) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val rowView = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.textview_order, parent, false)

        val order = Orders[position]

        rowView.findViewById<TextView>(R.id.CUSTOMERNAME).text = order?.CUSTOMERNAME
        rowView.findViewById<TextView>(R.id.CODE).text = order?.CODE
        rowView.findViewById<TextView>(R.id.UNITPRICE).text = order?.UNIT_PRICE.toString()
        rowView.findViewById<TextView>(R.id.DISCOUNT).text = order?.DISCOUNT.toString()

        return rowView
    }
}