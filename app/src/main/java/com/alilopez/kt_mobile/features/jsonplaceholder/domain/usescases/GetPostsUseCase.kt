package com.alilopez.kt_mobile.features.jsonplaceholder.domain.usescases

import com.alilopez.kt_mobile.features.jsonplaceholder.domain.entities.Posts
import com.alilopez.kt_mobile.features.jsonplaceholder.domain.repositories.PostsRepository


class GetPostsUseCase(
        private val repository: PostsRepository
    ) {

        suspend operator fun invoke(): Result<List<Posts>> {
            return try {
                val posts = repository.getPosts()

                val filteredPosts = posts.filter { it.title.isNotBlank() }

                if (filteredPosts.isEmpty()) {
                    Result.failure(Exception("No se encontraron post válidos"))
                } else {
                    Result.success(filteredPosts)
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }