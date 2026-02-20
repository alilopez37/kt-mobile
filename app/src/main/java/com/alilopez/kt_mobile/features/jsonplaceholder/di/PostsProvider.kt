package com.alilopez.kt_mobile.features.jsonplaceholder.di


import com.alilopez.kt_mobile.core.network.RetrofitClient
import com.alilopez.kt_mobile.features.jsonplaceholder.data.datasources.remote.api.JsonPlaceHolderApi
import com.alilopez.kt_mobile.features.jsonplaceholder.data.repositories.PostsRepositoryImpl
import com.alilopez.kt_mobile.features.jsonplaceholder.domain.repositories.PostsRepository
import com.alilopez.kt_mobile.features.jsonplaceholder.domain.usescases.GetPostsUseCase
import com.alilopez.kt_mobile.features.jsonplaceholder.presentation.viewmodels.PostsViewModelFactory

class PostsProvider {

    private val retrofit = RetrofitClient.retrofit

    private val apiService: JsonPlaceHolderApi by lazy {
        retrofit.create(JsonPlaceHolderApi::class.java)
    }

    private val myRepository: PostsRepository by lazy {
        PostsRepositoryImpl(apiService)
    }

    private val getPostsUseCase: GetPostsUseCase by lazy {
        GetPostsUseCase(myRepository)
    }

    val postsViewModelFactory: PostsViewModelFactory by lazy {
        PostsViewModelFactory(getPostsUseCase)
    }
}