package com.example.c39b_soniya.repo

import com.example.c39b_soniya.model.ProductModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class ProductRepoImpl : ProductRepo {

    val database: FirebaseDatabase = FirebaseDatabase.getInstance()
    val ref: DatabaseReference = database.getReference("products")

    override fun addProduct(model: ProductModel, callback: (Boolean, String) -> Unit) {
        val id = if (model.productId.isEmpty()) ref.push().key ?: "" else model.productId
        val finalModel = if (model.productId.isEmpty()) model.copy(productId = id) else model
        ref.child(id).setValue(finalModel)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    callback(true, "Product added successfully")
                } else {
                    callback(false, task.exception?.message ?: "Failed to add product")
                }
            }
    }

    override fun updateProduct(
        productId: String,
        data: Map<String, Any>,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(productId).updateChildren(data)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    callback(true, "Product updated successfully")
                } else {
                    callback(false, task.exception?.message ?: "Failed to update product")
                }
            }
    }

    override fun deleteProduct(productId: String, callback: (Boolean, String) -> Unit) {
        ref.child(productId).removeValue()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    callback(true, "Product deleted successfully")
                } else {
                    callback(false, task.exception?.message ?: "Failed to delete product")
                }
            }
    }

    override fun getProductById(
        productId: String,
        callback: (Boolean, String, ProductModel?) -> Unit
    ) {
        ref.child(productId).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val product = snapshot.getValue(ProductModel::class.java)
                    callback(true, "Product fetched successfully", product)
                } else {
                    callback(false, "Product not found", null)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false, error.message, null)
            }
        })
    }

    override fun getAllProducts(callback: (Boolean, String, List<ProductModel>?) -> Unit) {
        ref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val productList = mutableListOf<ProductModel>()
                if (snapshot.exists()) {
                    for (childSnapshot in snapshot.children) {
                        val product = childSnapshot.getValue(ProductModel::class.java)
                        if (product != null) {
                            productList.add(product)
                        }
                    }
                    callback(true, "Products fetched successfully", productList)
                } else {
                    callback(false, "No products found", null)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false, error.message, null)
            }
        })
    }

    override fun searchProducts(
        query: String,
        callback: (Boolean, String, List<ProductModel>?) -> Unit
    ) {
        ref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val productList = mutableListOf<ProductModel>()
                if (snapshot.exists()) {
                    val lowerQuery = query.lowercase()
                    for (childSnapshot in snapshot.children) {
                        val product = childSnapshot.getValue(ProductModel::class.java)
                        if (product != null) {
                            if (product.productName.lowercase().contains(lowerQuery) ||
                                product.category.lowercase().contains(lowerQuery) ||
                                product.productDescription.lowercase().contains(lowerQuery)
                            ) {
                                productList.add(product)
                            }
                        }
                    }
                    callback(true, "Products retrieved", productList)
                } else {
                    callback(false, "No products found", null)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false, error.message, null)
            }
        })
    }

    override fun filterByCategory(
        category: String,
        callback: (Boolean, String, List<ProductModel>?) -> Unit
    ) {
        ref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val productList = mutableListOf<ProductModel>()
                if (snapshot.exists()) {
                    for (childSnapshot in snapshot.children) {
                        val product = childSnapshot.getValue(ProductModel::class.java)
                        if (product != null && product.category.equals(category, ignoreCase = true)) {
                            productList.add(product)
                        }
                    }
                    callback(true, "Products filtered by category", productList)
                } else {
                    callback(false, "No products found", null)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false, error.message, null)
            }
        })
    }

    override fun filterByPriceRange(
        minPrice: Double,
        maxPrice: Double,
        callback: (Boolean, String, List<ProductModel>?) -> Unit
    ) {
        ref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val productList = mutableListOf<ProductModel>()
                if (snapshot.exists()) {
                    for (childSnapshot in snapshot.children) {
                        val product = childSnapshot.getValue(ProductModel::class.java)
                        if (product != null && product.productPrice in minPrice..maxPrice) {
                            productList.add(product)
                        }
                    }
                    callback(true, "Products filtered by price range", productList)
                } else {
                    callback(false, "No products found", null)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false, error.message, null)
            }
        })
    }
}