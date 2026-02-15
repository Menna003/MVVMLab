package com.example.coroutinesretrofit.view.listOfProducts.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.coroutinesretrofit.data.local.ProductDB
import com.example.coroutinesretrofit.data.local.ProductsLocalDataSource
import com.example.coroutinesretrofit.data.remote.ProductRemoteDataSource
import com.example.coroutinesretrofit.data.repo.ProductRepository
import com.example.coroutinesretrofit.ui.theme.CoroutinesRetrofitTheme
import com.example.coroutinesretrofit.view.listOfProducts.viewModel.ProductViewModelFactory
import com.example.coroutinesretrofit.view.details.view.DetailsScreen
import com.example.coroutinesretrofit.view.listOfProducts.viewModel.ProductViewModel

class ProductScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoroutinesRetrofitTheme {
                ProductScreen()
            }
        }
    }
}


@Composable
fun ProductScreen() {
    val context = LocalContext.current

    val productDao = remember { ProductDB.getInstance(context).getProductDao() }
    val localDataSource = remember { ProductsLocalDataSource(productDao) }
    val remoteDataSource = remember { ProductRemoteDataSource() }
    val repository = remember { ProductRepository(remoteDataSource, localDataSource) }

    val factory = remember { ProductViewModelFactory(repository) }
    val viewModel: ProductViewModel = viewModel(factory = factory)

    val products by viewModel.products.observeAsState(emptyList())

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        items(products) { product ->
            ProductCard(
                product = product,
                onFavoriteClick = { viewModel.toggleFavorite(it) },
                onClick = { clickedProduct ->
                    val intent = Intent(context, DetailsScreen::class.java)
                    intent.putExtra("productId", clickedProduct.id)
                    context.startActivity(intent)
                }
            )
        }
    }
}