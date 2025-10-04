package com.example.myapp.vm

import androidx.lifecycle.*
import com.example.myapp.data.local.entities.PostEntity
import com.example.myapp.data.repository.PostRepository
import kotlinx.coroutines.launch

class PostViewModel(private val repo: PostRepository = PostRepository()) : ViewModel() {


    val posts: LiveData<List<PostEntity>> = repo.getPostsFlow().asLiveData()

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun refreshPostsFromRemote() {
        viewModelScope.launch {
            _isLoading.value = true
            repo.fetchAndCachePosts()
            _isLoading.value = false
        }
    }

    fun getPostById(id: Int, callback: (PostEntity?) -> Unit) {
        viewModelScope.launch {
            val post = repo.getPostById(id)
            callback(post)
        }
    }
}
