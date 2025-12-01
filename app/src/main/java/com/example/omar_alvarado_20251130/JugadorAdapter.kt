package com.example.omar_alvarado_20251130

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class JugadorAdapter(
    context: Context,
    private val jugadores: List<Jugador>
) : ArrayAdapter<Jugador>(context, R.layout.item_jugador, jugadores) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_jugador, parent, false)

        val jugador = jugadores[position]

        view.findViewById<TextView>(R.id.txtNombre).text = jugador.nombre
        view.findViewById<TextView>(R.id.txtEquipo).text = jugador.equipo
        view.findViewById<ImageView>(R.id.imgJugador).setImageResource(jugador.imagen)

        return view
    }
}