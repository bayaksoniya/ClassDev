package com.example.c39b_soniya.model

data class ProductModel(
    var productId: String = "",
    var productName: String = "",
    var productDescription: String = "",
    var productPrice: Double = 0.0,
    var category: String = "",
    var imageUrl: String = ""


    ) {
    fun toMap(): Map<String, Any> {
        return mapOf(
            "productName" to productName,
            "productDescription" to productDescription,
            "productPrice" to productPrice,
            "category" to category,
            "imageUrl" to imageUrl,

            )
    }
}