package com.example.c39b_soniya.view

import android.app.Activity
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.c39b_soniya.model.ProductModel
import com.example.c39b_soniya.repo.ImageRepo
import com.example.c39b_soniya.repo.ImageRepoImpl
import com.example.c39b_soniya.repo.ProductRepo
import com.example.c39b_soniya.repo.ProductRepoImpl
import com.example.c39b_soniya.ui.theme.PurpleGrey80
import com.example.c39b_soniya.utils.ImageUtils
import com.example.c39b_soniya.viewmodel.ImageViewModel
import com.example.c39b_soniya.viewmodel.ProductViewModel

class AddProductActivity : ComponentActivity() {
    private lateinit var imageUtils: ImageUtils
    private var selectedImageUri by mutableStateOf<Uri?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        imageUtils = ImageUtils(this)
        imageUtils.registerLaunchers { uri ->
            selectedImageUri = uri
        }
        setContent {
            AddProductBody(
                selectedImageUriParam = selectedImageUri,
                onPickImageParam = { imageUtils.launchImagePicker() }
            )
        }
    } 
}

@Composable
fun AddProductBody(
    selectedImageUriParam: Uri? = null,
    onPickImageParam: (() -> Unit)? = null
) {
    var selectedImageUriState by remember { mutableStateOf<Uri?>(null) }
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUriState = uri
    }

    val currentImageUri = selectedImageUriParam ?: selectedImageUriState

    val handlePickImage = {
        if (onPickImageParam != null) {
            onPickImageParam()
        } else {
            galleryLauncher.launch("image/*")
        }
    }

    val context = LocalContext.current
    val activity = context as? Activity
    val isPreview = LocalInspectionMode.current
    val productViewModel = remember {
        if (isPreview) {
            ProductViewModel(object : ProductRepo {
                override fun addProduct(model: ProductModel, callback: (Boolean, String) -> Unit) {}
                override fun updateProduct(productId: String, data: Map<String, Any>, callback: (Boolean, String) -> Unit) {}
                override fun deleteProduct(productId: String, callback: (Boolean, String) -> Unit) {}
                override fun getProductById(productId: String, callback: (Boolean, String, ProductModel?) -> Unit) {}
                override fun getAllProducts(callback: (Boolean, String, List<ProductModel>?) -> Unit) {}
                override fun searchProducts(query: String, callback: (Boolean, String, List<ProductModel>?) -> Unit) {}
                override fun filterByCategory(category: String, callback: (Boolean, String, List<ProductModel>?) -> Unit) {}
                override fun filterByPriceRange(minPrice: Double, maxPrice: Double, callback: (Boolean, String, List<ProductModel>?) -> Unit) {}
            })
        } else {
            ProductViewModel(ProductRepoImpl())
        }
    }
    val commonViewModel = remember {
        if (isPreview) {
            ImageViewModel(object : ImageRepo {
                override fun uploadImage(context: Context, imageUri: Uri, callback: (String?) -> Unit) {}
                override fun getFileNameFromUri(context: Context, imageUri: Uri): String? = null
            })
        } else {
            ImageViewModel(ImageRepoImpl())
        }
    }

    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 15.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(15.dp))
                Text(
                    text = "Add Product",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(15.dp))

                Card(
                    onClick = { handlePickImage() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    shape = RoundedCornerShape(15.dp),
                    colors = CardDefaults.cardColors(containerColor = PurpleGrey80)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        if (currentImageUri != null) {
                            AsyncImage(
                                model = currentImageUri,
                                contentDescription = "Selected Image",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(15.dp)),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AddAPhoto,
                                    contentDescription = "Select Image",
                                    modifier = Modifier.size(48.dp),
                                    tint = Color.DarkGray
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Tap to select image from gallery",
                                    color = Color.DarkGray,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(15.dp),
                    placeholder = { Text("Product name") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = PurpleGrey80,
                        unfocusedContainerColor = PurpleGrey80,
                        focusedIndicatorColor = Blue,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )

                Spacer(modifier = Modifier.height(15.dp))
                OutlinedTextField(
                    value = price,
                    onValueChange = { price = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(15.dp),
                    placeholder = { Text("Product Price") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = PurpleGrey80,
                        unfocusedContainerColor = PurpleGrey80,
                        focusedIndicatorColor = Blue,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )

                Spacer(modifier = Modifier.height(15.dp))
                OutlinedTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(15.dp),
                    placeholder = { Text("Product Description") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = PurpleGrey80,
                        unfocusedContainerColor = PurpleGrey80,
                        focusedIndicatorColor = Blue,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (currentImageUri == null) {
                            Toast.makeText(context, "Please select an image first", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        if (name.isBlank() || price.isBlank() || desc.isBlank()) {
                            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                            return@Button
                        }

                        isLoading = true
                        commonViewModel.uploadImage(context, currentImageUri) { imageUrl ->
                            if (imageUrl != null) {
                                val model = ProductModel(
                                    productId = "",
                                    productName = name,
                                    productDescription = desc,
                                    productPrice = price.toDoubleOrNull() ?: 0.0,
                                    category = "",
                                    imageUrl = imageUrl
                                )
                                productViewModel.addProduct(model) { success, message ->
                                    isLoading = false
                                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                    if (success) {
                                        activity?.finish()
                                    }
                                }
                            } else {
                                isLoading = false
                                Toast.makeText(context, "Failed to upload image", Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    enabled = !isLoading,
                    shape = RoundedCornerShape(15.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    } else {
                        Text("Add Product", fontSize = 16.sp)
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddProductBodyPreview() {
    AddProductBody()
}