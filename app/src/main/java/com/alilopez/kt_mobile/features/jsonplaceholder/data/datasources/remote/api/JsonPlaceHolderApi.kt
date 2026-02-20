package com.alilopez.kt_mobile.features.jsonplaceholder.data.datasources.remote.api
import com.alilopez.kt_mobile.features.jsonplaceholder.data.datasources.remote.models.PostsDto
import retrofit2.http.GET

interface JsonPlaceHolderApi {
    @GET("posts")
    suspend fun getPosts(): List<PostsDto>
}