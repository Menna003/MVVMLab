package com.example.coroutinesretrofit.view.favorites.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.coroutinesretrofit.data.local.ProductDB
import com.example.coroutinesretrofit.data.local.ProductsLocalDataSource
import com.example.coroutinesretrofit.data.model.Product
import com.example.coroutinesretrofit.data.remote.ProductRemoteDataSource
import com.example.coroutinesretrofit.data.repo.ProductRepository
import com.example.coroutinesretrofit.ui.theme.CoroutinesRetrofitTheme
import com.example.coroutinesretrofit.view.favorites.viewModel.FavoritesViewModel
import com.example.coroutinesretrofit.view.favorites.viewModel.FavoritesViewModelFactory
import java.io.File
import androidx.lifecycle.viewmodel.compose.viewModel

class FavProductsScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoroutinesRetrofitTheme {
                FavScreen()
            }
        }
    }
}

@Composable
fun FavScreen() {
    val context = LocalContext.current

    val remoteDataSource = ProductRemoteDataSource()
    val localDataSource = ProductsLocalDataSource(ProductDB.getInstance(context).getProductDao())
    val repository = ProductRepository(remoteDataSource, localDataSource)

    val viewModel: FavoritesViewModel = viewModel(
        factory = FavoritesViewModelFactory(repository)
    )

    LaunchedEffect(Unit) {
        viewModel.loadFavorites()
    }

    val favoriteProducts by viewModel.favorites.observeAsState(emptyList())

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(favoriteProducts) { product ->
            FavProductItem(
                product = product,
                removeFromFav = { viewModel.removeFromFavorites(it) }
            )
        }
    }
}

@Composable
fun FavProductItem(product: Product, removeFromFav: (Product) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            AsyncImage(
                model = product.localImagePath?.let { File(it) } ?: product.images.firstOrNull(),
                contentDescription = product.title,
                modifier = Modifier.size(100.dp)
            )

            Column {
                Text(text = product.title, style = MaterialTheme.typography.titleMedium)
                Text(text = "Brand: ${product.brand}")
                Text(text = "Category: ${product.category}")
                Text(text = "Rating: ${product.rating}")

                Spacer(modifier = Modifier.height(8.dp))

                Button(onClick = { removeFromFav(product) }) {
                    Text(text = "Remove Favorite")
                }
            }
        }
    }
}