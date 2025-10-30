package com.example.micafeteriaapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.micafeteriaapp.Contratos.CafeContrato
import com.example.micafeteriaapp.Presentadores.CafePresentador
import com.example.micafeteriaapp.Vistas.ViewDetalles
import kotlin.jvm.java

class MainActivity : AppCompatActivity(), CafeContrato.View {

    // El presentador
    private lateinit var presenter: CafeContrato.Presenter

    // Los componentes de la UI
    private lateinit var spinnerCafes: Spinner
    private lateinit var btnVerDetalles: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        presenter = CafePresentador(this)

        spinnerCafes = findViewById(R.id.spinnerCafes)
        btnVerDetalles = findViewById(R.id.btnVerDetalles)

        btnVerDetalles.setOnClickListener {
            presenter.onVerDetallesClick()
        }

        spinnerCafes.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                presenter.onCafeSeleccionado(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // No hacer nada
            }
        }
        presenter.cargarCafes()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun mostrarNombresCafes(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCafes.adapter = adapter
    }

    override fun navegarADetalles(cafeId: Int) {
        val intent = Intent(this, ViewDetalles::class.java)
        intent.putExtra(ViewDetalles.EXTRA_CAFE_ID, cafeId)
        startActivity(intent)
    }
}