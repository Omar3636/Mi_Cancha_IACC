package com.example.omar_alvarado_20251130

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity

class VideoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video)

        val videoView = findViewById<VideoView>(R.id.videoView)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        val videoUri = Uri.parse("android.resource://$packageName/${R.raw.video_jugador2}")
        videoView.setVideoURI(videoUri)
        videoView.start()

        btnVolver.setOnClickListener {
            finish()
        }
    }
}