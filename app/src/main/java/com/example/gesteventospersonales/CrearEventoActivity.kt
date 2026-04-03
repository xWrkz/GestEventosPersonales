package com.example.gesteventospersonales

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CrearEventoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crear_evento)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etLugar = findViewById<EditText>(R.id.etLugar)
        val dpFecha = findViewById<DatePicker>(R.id.dpFecha)
        val tpHora = findViewById<TimePicker>(R.id.tpHora)
        val spTipo = findViewById<Spinner>(R.id.spTipo)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val tipos = arrayOf("Seleccione un tipo...", "Cumpleaños", "Reunión", "Salida", "Otro")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, tipos)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spTipo.adapter = adapter

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val lugar = etLugar.text.toString().trim()
            val tipoPosicion = spTipo.selectedItemPosition
            val tipo = spTipo.selectedItem.toString()

            if (nombre.isEmpty()) {
                etNombre.error = "El campo nombre no debe estar vacío"
                return@setOnClickListener
            }

            if (tipoPosicion == 0) {
                Toast.makeText(this, "Debe seleccionar un tipo de evento", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val fecha = "${dpFecha.dayOfMonth}/${dpFecha.month + 1}/${dpFecha.year}"
            val hora = String.format("%02d:%02d", tpHora.hour, tpHora.minute)

            val nuevoEvento = Evento(nombre, lugar, fecha, hora, tipo)

            val resultIntent = Intent()
            resultIntent.putExtra("EXTRA_EVENTO", nuevoEvento)
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}