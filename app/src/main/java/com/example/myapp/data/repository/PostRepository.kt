
package com.example.myapp.data.repository

import com.example.myapp.MyApplication
import com.example.myapp.data.local.PostDao
import com.example.myapp.data.local.entities.PostEntity
import com.example.myapp.data.remote.ApiService
import com.example.myapp.data.remote.PostDto
import com.example.myapp.data.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class PostRepository(
    private val postDao: PostDao = MyApplication.instance.database.postDao(),
    private val api: ApiService = RetrofitClient.apiService
) {

    fun getPostsFlow(): Flow<List<PostEntity>> = postDao.getAllPosts()

    suspend fun fetchAndCachePosts() {
        withContext(Dispatchers.IO) {
            try {
                val remote: List<PostDto> = api.getPosts()
                val entities: List<PostEntity> = remote.map { dto: PostDto ->
                    PostEntity(
                        id = dto.id,
                        userId = dto.userId,
                        title = dto.title,
                        body = dto.body
                    )
                }
                postDao.insertPosts(entities)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    suspend fun getPostById(id: Int): PostEntity? = withContext(Dispatchers.IO) {
        postDao.getPostById(id)
    }
}
