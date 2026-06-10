package com.tingtingclothingstore.tingtingdelivery.Models

import android.os.Parcel
import android.os.Parcelable
import java.util.Date

data class Order(
    val SALEID: String,
    var DELIVERED_BY: Int,
    val CUSTOMERNAME: String,
    val CODE:String,
    val INVOICENUMBER: String,
    val UNIT_PRICE: Float,
    val DISCOUNT: Float,
    val SOLD_DATE: Date,
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString().toString(),
        parcel.readInt().toInt(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readFloat(),
        parcel.readFloat(),
        TODO("SOLD_DATE")
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(SALEID)
        parcel.writeInt(DELIVERED_BY)
        parcel.writeString(CUSTOMERNAME)
        parcel.writeString(CODE)
        parcel.writeString(INVOICENUMBER)
        parcel.writeFloat(UNIT_PRICE)
        parcel.writeFloat(DISCOUNT)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Order> {
        override fun createFromParcel(parcel: Parcel): Order {
            return Order(parcel)
        }

        override fun newArray(size: Int): Array<Order?> {
            return arrayOfNulls(size)
        }
    }
}