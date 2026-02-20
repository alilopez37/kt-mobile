package com.alilopez.kt_mobile.features.jsonplaceholder.domain.repositories

import com.alilopez.kt_mobile.features.jsonplaceholder.domain.entities.Posts


interface PostsRepository {
        suspend fun getPosts(): List<Posts>
}