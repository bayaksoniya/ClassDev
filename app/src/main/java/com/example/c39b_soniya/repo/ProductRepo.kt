package com.example.c39b_soniya.repo

import com.example.c39b_soniya.model.ProductModel

interface ProductRepo {
    fun addProduct(model: ProductModel, callback: (Boolean, String) -> Unit)

    fun updateProduct(productId: String, data: Map<String, Any>, callback: (Boolean, String) -> Unit)

    fun deleteProduct(productId: String, callback: (Boolean, String) -> Unit)

    fun getProductById(productId: String, callback: (Boolean, String, ProductModel?) -> Unit)
    fun getAllProducts(callback: (Boolean, String, List<ProductModel>?) -> Unit)

    fun searchProducts(query: String, callback: (Boolean, String, List<ProductModel>?) -> Unit)

    fun filterByCategory(category: String, callback: (Boolean, String, List<ProductModel>?) -> Unit)
    fun filterByPriceRange(
        minPrice: Double,
        maxPrice: Double,
        callback: (Boolean, String, List<ProductModel>?) -> Unit
    )
}