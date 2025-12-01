package com.example.omar_alvarado_20251130

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

data class Jugador(
    val id: Int,
    val nombre: String,
    val equipo: String,
    val imagen: Int
)

class JugadoresActivity : AppCompatActivity() {

    private val jugadores = listOf(
        Jugador(1, "Romario", "Brazil", R.drawable.jugador1),
        Jugador(2, "Paolo Maldini", "Italia", R.drawable.jugador2),
        Jugador(3, "Jurgen Klinsmann", "Alemania", R.drawable.jugador3),
        Jugador(4, "Jose Rene Higuita", "Colombia", R.drawable.jugador4),
        Jugador(5, "Diego Armando Maradona", "Argentina", R.drawable.jugador5)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_jugadores)

        val listaJugadores = findViewById<ListView>(R.id.listaJugadores)
        val adaptador = JugadorAdapter(this, jugadores)
        listaJugadores.adapter = adaptador

        listaJugadores.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val jugador = jugadores[position]

            if (position == 1) {
                val intent = Intent(this, VideoActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Seleccionado: ${jugador.nombre}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}