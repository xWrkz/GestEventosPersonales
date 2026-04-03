package com.example.gesteventospersonales

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class EventoAdapter(
    private val listaEventos: List<Evento>,
    private val clickListener: (Evento) -> Unit
) : RecyclerView.Adapter<EventoAdapter.EventoViewHolder>() {

    class EventoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombre: TextView = view.findViewById(R.id.tvNombreItem)
        val tvFecha: TextView = view.findViewById(R.id.tvFechaItem)
        val ivIcono: ImageView = view.findViewById(R.id.ivIconoItem)
        val cardEvento: CardView = view.findViewById(R.id.cardEvento)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_evento, parent, false)
        return EventoViewHolder(view)
    }

    override fun onBindViewHolder(holder: EventoViewHolder, position: Int) {
        val evento = listaEventos[position]
        val context = holder.itemView.context

        holder.tvNombre.text = evento.nombre
        holder.tvFecha.text = context.getString(
            R.string.formato_item_fecha,
            evento.fecha,
            evento.hora
        )

        val colorRes = when (evento.tipo) {
            "Cumpleaños" -> R.color.color_cumpleanos
            "Reunión" -> R.color.color_reunion
            "Salida" -> R.color.color_salida
            else -> R.color.color_otro
        }
        
        val iconoRes = when (evento.tipo) {
            "Cumpleaños" -> R.drawable.birthday
            "Reunión" -> R.drawable.business
            "Salida" -> R.drawable.exit
            else -> R.drawable.other
        }

        val color = ContextCompat.getColor(context, colorRes)
        holder.cardEvento.setCardBackgroundColor(color)
        holder.ivIcono.setImageResource(iconoRes)

        holder.itemView.setOnClickListener { clickListener(evento) }
    }

    override fun getItemCount() = listaEventos.size
}