package com.example.c39b_soniya.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.c39b_soniya.model.ProductModel
import com.example.c39b_soniya.repo.ProductRepo

class ProductViewModel(private val repo: ProductRepo) : ViewModel() {

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> get() = _loading

    private val _product = MutableLiveData<ProductModel?>()
    val product: LiveData<ProductModel?> get() = _product

    private val _allProducts = MutableLiveData<List<ProductModel>>()
    val allProducts: LiveData<List<ProductModel>> get() = _allProducts

    // Optional backing property if needed
    private val _products = MutableLiveData<List<ProductModel>>()
    val products: LiveData<List<ProductModel>> get() = _products

    fun addProduct(model: ProductModel, callback: (Boolean, String) -> Unit) {
        _loading.value = true
        repo.addProduct(model) { success, msg ->
            _loading.value = false
            callback(success, msg)
        }
    }

    fun updateProduct(
        productId: String,
        data: Map<String, Any>,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.value = true
        repo.updateProduct(productId, data) { success, msg ->
            _loading.value = false
            callback(success, msg)
        }
    }

    fun editProduct(
        productId: String,
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {
        updateProduct(productId, model.toMap(), callback)
    }

    fun deleteProduct(productId: String, callback: (Boolean, String) -> Unit) {
        _loading.value = true
        repo.deleteProduct(productId) { success, msg ->
            _loading.value = false
            callback(success, msg)
        }
    }

    fun getProductById(productId: String) {
        _loading.value = true
        repo.getProductById(productId) { success, _, data ->
            _loading.value = false
            _product.value = if (success) data else null
        }
    }

    fun getAllProducts() {
        _loading.value = true
        repo.getAllProducts { success, _, data ->
            _loading.value = false
            val list = if (success) data ?: emptyList() else emptyList()
            _allProducts.value = list
            _products.value = list
        }
    }

    fun searchProducts(query: String) {
        _loading.value = true
        repo.searchProducts(query) { success, _, data ->
            _loading.value = false
            val list = if (success) data ?: emptyList() else emptyList()
            _allProducts.value = list
            _products.value = list
        }
    }

    fun filterByCategory(category: String) {
        _loading.value = true
        repo.filterByCategory(category) { success, _, data ->
            _loading.value = false
            val list = if (success) data ?: emptyList() else emptyList()
            _allProducts.value = list
            _products.value = list
        }
    }

    fun filterByPriceRange(minPrice: Double, maxPrice: Double) {
        _loading.value = true
        repo.filterByPriceRange(minPrice, maxPrice) { success, _, data ->
            _loading.value = false
            val list = if (success) data ?: emptyList() else emptyList()
            _allProducts.value = list
            _products.value = list
        }
    }
}
