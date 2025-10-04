package com.example.myapp

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.myapp.data.local.AppDatabase

class MyApplication : Application() {
    companion object {
        lateinit var instance: MyApplication
            private set
    }

    lateinit var database: AppDatabase

    override fun onCreate() {
        super.onCreate()
        instance = this
        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "myapp-db"
        ).fallbackToDestructiveMigration().build()
    }
}
