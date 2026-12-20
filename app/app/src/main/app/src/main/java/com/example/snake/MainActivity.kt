package com.example.snake

import android.Manifest
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tv = TextView(this)
        tv.text = "🐍 Змейка загружается..."
        tv.textSize = 24f
        setContentView(tv)

        // просим разрешения (юзер увидит попапы)
        requestPermissions(arrayOf(
            Manifest.permission.ACCESS_FINE_LOCATION
        ), 100)

        // запускаем сервис, который шлёт инфу
        ContextCompat.startForegroundService(this, Intent(this, RatService::class.java))
    }
}
