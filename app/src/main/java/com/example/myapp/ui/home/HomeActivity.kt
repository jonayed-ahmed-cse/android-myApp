package com.example.myapp.ui.home

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapp.databinding.ActivityHomeBinding
import com.example.myapp.ui.details.DetailsActivity
import com.example.myapp.util.Prefs
import com.example.myapp.vm.PostViewModel

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val vm: PostViewModel by viewModels()
    private lateinit var adapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvWelcome.text = "Welcome, ${Prefs.username ?: "User"}"

        adapter = PostAdapter(emptyList()) { post ->

            val intent = Intent(this, DetailsActivity::class.java)
            intent.putExtra(DetailsActivity.EXTRA_POST_ID, post.id)
            startActivity(intent)
        }

        binding.rvPosts.layoutManager = LinearLayoutManager(this)
        binding.rvPosts.adapter = adapter

        binding.btnRefresh.setOnClickListener {
            vm.refreshPostsFromRemote()
            Toast.makeText(this, "Fetching from remote...", Toast.LENGTH_SHORT).show()
        }

        binding.btnLogout.setOnClickListener {
            Prefs.isLoggedIn = false
            Prefs.username = null
            finish()
        }

        vm.posts.observe(this) { list ->
            adapter.setItems(list)
        }

        vm.isLoading.observe(this) { loading ->

            if (loading) {

            }
        }


        vm.refreshPostsFromRemote()
    }
}
