package com.example.gesteventospersonales

import android.content.Intent
import android.net.Uri
import android.os.Build // Importante para la validación de versión
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.net.toUri

class DetalleEventoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_evento)

        val layoutPrincipal = findViewById<LinearLayout>(R.id.layoutDetalle)
        val ivIcono = findViewById<ImageView>(R.id.ivIcono)
        val tvNombre = findViewById<TextView>(R.id.tvDetalleNombre)
        val tvLugar = findViewById<TextView>(R.id.tvDetalleLugar)
        val tvFecha = findViewById<TextView>(R.id.tvDetalleFecha)
        val btnCompartir = findViewById<Button>(R.id.btnCompartir)
        val btnMapa = findViewById<Button>(R.id.btnMapa)

        val evento = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("EXTRA_EVENTO", Evento::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("EXTRA_EVENTO") as? Evento
        }

        evento?.let { ev ->
            tvNombre.text = ev.nombre
            tvLugar.text = getString(R.string.detalle_lugar, ev.lugar)
            tvFecha.text = getString(R.string.detalle_fecha_hora, ev.fecha, ev.hora)

            when (ev.tipo) {
                "Cumpleaños" -> {
                    layoutPrincipal.setBackgroundColor(ContextCompat.getColor(this, R.color.color_cumpleanos))
                    ivIcono.setImageResource(R.drawable.birthday)
                }
                "Reunión" -> {
                    layoutPrincipal.setBackgroundColor(ContextCompat.getColor(this, R.color.color_reunion))
                    ivIcono.setImageResource(R.drawable.business)
                }
                "Salida" -> {
                    layoutPrincipal.setBackgroundColor(ContextCompat.getColor(this, R.color.color_salida))
                    ivIcono.setImageResource(R.drawable.exit)
                }
                "Otro" -> {
                    layoutPrincipal.setBackgroundColor(ContextCompat.getColor(this, R.color.color_otro))
                    ivIcono.setImageResource(R.drawable.other)
                }
            }

            btnCompartir.setOnClickListener {
                val shareText = "¡Te invito a mi evento!\nEvento: ${ev.nombre}\nLugar: ${ev.lugar}\nCuándo: ${ev.fecha} a las ${ev.hora}"
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareText)
                }
                startActivity(Intent.createChooser(intent, "Compartir evento"))
            }

            btnMapa.setOnClickListener {
                val uri = "geo:0,0?q=${Uri.encode(ev.lugar)}".toUri()
                val mapIntent = Intent(Intent.ACTION_VIEW, uri)
                mapIntent.setPackage("com.google.android.apps.maps")
                startActivity(mapIntent)
            }
        }
    }
}