package com.example.myapp.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp.databinding.ActivityLoginBinding
import com.example.myapp.ui.home.HomeActivity
import com.example.myapp.util.Prefs
import com.example.myapp.vm.LoginViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val vm: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        if (Prefs.isLoggedIn) {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val u = binding.etUsername.text.toString().trim()
            val p = binding.etPassword.text.toString().trim()
            vm.login(u, p)
        }

        vm.loginState.observe(this) { result ->
            result.onSuccess {

                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }.onFailure { ex ->
                Toast.makeText(this, ex.message ?: "Login failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
