package com.example.myapp.ui.details

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp.databinding.ActivityDetailsBinding
import com.example.myapp.vm.PostViewModel

class DetailsActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_POST_ID = "extra_post_id"
    }

    private lateinit var binding: ActivityDetailsBinding
    private val vm: PostViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val postId = intent.getIntExtra(EXTRA_POST_ID, -1)
        if (postId == -1) {
            finish()
            return
        }

        vm.getPostById(postId) { post ->
            runOnUiThread {
                if (post != null) {
                    binding.tvTitle.text = post.title
                    binding.tvUserId.text = "User ID: ${post.userId}"
                    binding.tvBody.text = post.body
                } else {
                    binding.tvTitle.text = "Not found"
                }
            }
        }
    }
}
