package com.example.myapp.vm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapp.util.Prefs

class LoginViewModel : ViewModel() {

    private val _loginState = MutableLiveData<Result<Boolean>>()
    val loginState: LiveData<Result<Boolean>> = _loginState

    fun login(username: String, password: String) {

        if (username.isBlank() || password.isBlank()) {
            _loginState.value = Result.failure(Exception("Username and password must not be empty"))
            return
        }
        Prefs.isLoggedIn = true
        Prefs.username = username
        _loginState.value = Result.success(true)
    }

    fun logout() {
        Prefs.clear()
    }
}
