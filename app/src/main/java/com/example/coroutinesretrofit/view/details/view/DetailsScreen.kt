package com.example.coroutinesretrofit.view.details.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.coroutinesretrofit.data.local.ProductDB
import com.example.coroutinesretrofit.data.local.ProductsLocalDataSource
import com.example.coroutinesretrofit.data.remote.ProductRemoteDataSource
import com.example.coroutinesretrofit.data.repo.ProductRepository
import com.example.coroutinesretrofit.view.details.viewModel.DetailsViewModel
import com.example.coroutinesretrofit.view.details.viewModel.DetailsViewModelFactory

class DetailsScreen : ComponentActivity() {

    private lateinit var viewModel: DetailsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = ProductRepository(
            remote = ProductRemoteDataSource(),
            local = ProductsLocalDataSource(
                ProductDB.getInstance(applicationContext).getProductDao()
            )
        )

        val factory = DetailsViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[DetailsViewModel::class.java]

        val productId = intent.getIntExtra("productId", -1)
        viewModel.setProductId(productId)

        setContent {
            MaterialTheme {
                val product by viewModel.product.observeAsState()

                product?.let { item ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Top,
                        horizontalAlignment = Alignment.Start
                    ) {

                        AsyncImage(
                            model = item.localImagePath ?: item.images.firstOrNull(),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        item.description?.let {
                            Text(
                                text = it,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Rating: ${item.rating} ⭐",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Brand: ${item.brand}",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Category: ${item.category}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

        viewModel.loadProduct()
    }
}