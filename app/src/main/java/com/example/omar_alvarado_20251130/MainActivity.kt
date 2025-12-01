package com.example.omar_alvarado_20251130

import android.content.Intent
import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var animacionFutbol: AnimationDrawable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val imagenAnimacion = findViewById<ImageView>(R.id.animacionFutbol).apply {
            setBackgroundResource(R.drawable.animacion_balon)
            animacionFutbol = background as AnimationDrawable
        }

        animacionFutbol.start()

        findViewById<Button>(R.id.btnJugadores).setOnClickListener {
            startActivity(Intent(this, JugadoresActivity::class.java))
        }

        findViewById<Button>(R.id.btnGrafico).setOnClickListener {
            startActivity(Intent(this, GraficoActivity::class.java))
        }

        findViewById<Button>(R.id.btnCamara).setOnClickListener {
            startActivity(Intent(this, CamaraActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        animacionFutbol.start()
    }

    override fun onPause() {
        super.onPause()
        animacionFutbol.stop()
    }
}