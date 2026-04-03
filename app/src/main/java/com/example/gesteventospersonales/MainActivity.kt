package com.example.gesteventospersonales

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.util.ArrayList

class MainActivity : AppCompatActivity() {

    private var listaEventos = mutableListOf<Evento>()
    private lateinit var adapter: EventoAdapter
    private lateinit var layoutEmpty: LinearLayout

    private val registrarEvento = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val intent = result.data
            val evento = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                intent?.getSerializableExtra("EXTRA_EVENTO", Evento::class.java)
            } else {
                @Suppress("DEPRECATION")
                intent?.getSerializableExtra("EXTRA_EVENTO") as? Evento
            }
            
            evento?.let {
                listaEventos.add(it)
                adapter.notifyItemInserted(listaEventos.size - 1)
                actualizarEstadoVacio()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        layoutEmpty = findViewById(R.id.layoutEmpty)
        val rv = findViewById<RecyclerView>(R.id.rvEventos)
        val fabTema = findViewById<FloatingActionButton>(R.id.fabTema)

        if (savedInstanceState != null) {
            val savedList = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                savedInstanceState.getSerializable("LISTA_KEY", ArrayList::class.java) as? ArrayList<Evento>
            } else {
                @Suppress("DEPRECATION")
                savedInstanceState.getSerializable("LISTA_KEY") as? ArrayList<Evento>
            }
            savedList?.let { 
                listaEventos = it.toMutableList() 
            }
        }

        adapter = EventoAdapter(listaEventos) { evento ->
            val intent = Intent(this, DetalleEventoActivity::class.java)
            intent.putExtra("EXTRA_EVENTO", evento)
            startActivity(intent)
        }

        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        findViewById<FloatingActionButton>(R.id.fabAgregar).setOnClickListener {
            val intent = Intent(this, CrearEventoActivity::class.java)
            registrarEvento.launch(intent)
        }

        actualizarIconoTema(fabTema)
        actualizarEstadoVacio()

        fabTema.setOnClickListener {
            val isDarkMode = AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES
            if (isDarkMode) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putSerializable("LISTA_KEY", ArrayList(listaEventos))
    }

    private fun actualizarIconoTema(fab: FloatingActionButton) {
        val isDarkMode = AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES
        if (isDarkMode) {
            fab.setImageResource(R.drawable.ic_sun)
        } else {
            fab.setImageResource(R.drawable.ic_moon)
        }
    }

    private fun actualizarEstadoVacio() {
        if (listaEventos.isEmpty()) {
            layoutEmpty.visibility = View.VISIBLE
        } else {
            layoutEmpty.visibility = View.GONE
        }
    }
}