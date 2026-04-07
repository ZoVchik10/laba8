package com.example.laba8

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        createAndRender()

        binding.generateColors Button . setOnClickListener { createAndRender() }
    }

    private fun createAndRender() {
        renderSquares(createSquares())
    }

    private fun createSquares(): Squares {
        return Squares(
            size = Random.nextInt(from:5, until:11),
        colorProducer = { -Random.nextInt(until: 0xFFFFFF) }
        )
    }

    private fun renderSquares(squares: Squares) = with(binding) {
