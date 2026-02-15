package com.example.coroutinesretrofit

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.coroutinesretrofit.ui.theme.CoroutinesRetrofitTheme
import com.example.coroutinesretrofit.view.favorites.view.FavProductsScreen
import com.example.coroutinesretrofit.view.listOfProducts.view.ProductScreenActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoroutinesRetrofitTheme {
                HomeScreen()

            }
        }
    }

    @Composable
    fun HomeScreen() {
        val context = this@MainActivity

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {

                Image(
                    painter = painterResource(id = R.drawable.android_logo),
                    contentDescription = "Android Logo",
                    modifier = Modifier
                        .size(200.dp)
                        .padding(bottom = 32.dp)
                )

                Button(
                    onClick = {
                        val intent = Intent(context, ProductScreenActivity::class.java)
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .padding(bottom = 16.dp)
                ) {
                    Text(text = "Products")
                }


                Button(
                    onClick = {
                        val intent = Intent(context, FavProductsScreen::class.java)
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth(0.7f)
                ) {
                    Text(text = "Favorites")
                }
            }
        }
    }
}
