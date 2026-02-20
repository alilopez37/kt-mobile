import com.alilopez.kt_mobile.features.jsonplaceholder.domain.entities.Posts


data class PostsUIState (
    val isLoading: Boolean = false,
    val posts: List<Posts> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
    )