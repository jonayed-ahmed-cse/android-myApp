package com.example.myapp.util

import android.content.Context
import android.content.SharedPreferences
import com.example.myapp.MyApplication

object Prefs {
    private const val PREFS_NAME = "myapp_prefs"
    private const val KEY_IS_LOGGED_IN = "is_logged_in"
    private const val KEY_USERNAME = "username"

    private val prefs: SharedPreferences by lazy {
        MyApplication.instance.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()

    var username: String?
        get() = prefs.getString(KEY_USERNAME, null)
        set(value) = prefs.edit().putString(KEY_USERNAME, value).apply()

    fun clear() {
        prefs.edit().clear().apply()
    }
}
