package com.tingtingclothingstore.tingtingdelivery.Models

data class Sale(
    val SALEID: String,
    val INVENTORYID: String,
    val INVENTORYCODE: String,
    val SALE_ORDER_NUMBER: Int,
    val CODE: String,
    val PRODUCT_NAME: String,
    val ITEM_NAME: String,
    val QTY: Int,
    val UNIT_PRICE: String,
    val DISCOUNT: String,
    var STATUS: String,
    var DELIVERED_BY: Int = 1,
    var CUSTOMERNAME: String?
)