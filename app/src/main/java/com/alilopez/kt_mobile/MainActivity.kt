package com.alilopez.kt_mobile

import PostsScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.alilopez.kt_mobile.core.ui.theme.KtmobileTheme
import com.alilopez.kt_mobile.features.jsonplaceholder.di.PostsProvider

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val postsProvider = PostsProvider()

        enableEdgeToEdge()
        setContent {
            KtmobileTheme {
                PostsScreen(postsProvider.postsViewModelFactory)
            }
        }
    }
}

