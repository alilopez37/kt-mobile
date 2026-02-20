package com.alilopez.kt_mobile.features.jsonplaceholder.data.repositories
import android.util.Log
import com.alilopez.kt_mobile.features.jsonplaceholder.data.datasources.remote.api.JsonPlaceHolderApi
import com.alilopez.kt_mobile.features.jsonplaceholder.data.datasources.remote.mapper.toDomain
import com.alilopez.kt_mobile.features.jsonplaceholder.domain.entities.Posts
import com.alilopez.kt_mobile.features.jsonplaceholder.domain.repositories.PostsRepository


class PostsRepositoryImpl(
        private val api: JsonPlaceHolderApi
) : PostsRepository {

    override suspend fun getPosts(): List<Posts> {
        val response = api.getPosts()
        Log.d("JsonPlaceHolder",response.toString())
        return response.map { it.toDomain() }
    }
}