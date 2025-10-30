package com.example.micafeteriaapp.Presentadores

import com.example.micafeteriaapp.Contratos.CafeContrato
import com.example.micafeteriaapp.Modelos.CafeModelo
import com.example.micafeteriaapp.Modelos.VariedadCafe

class CafePresentador (private var view: CafeContrato.View) : CafeContrato.Presenter {

    private val modelo: CafeContrato.Modelo = CafeModelo()

    private var cafes: List<VariedadCafe> = emptyList()

    private var cafeSeleccionadoId: Int = -1

    override fun cargarCafes() {
        cafes = modelo.obtenerVariedadCafe()
        val nombres = cafes.map { it.nombre }

        view.mostrarNombresCafes(nombres)
        if (cafes.isNotEmpty()) {
            cafeSeleccionadoId = cafes[0].id
        }
    }

    override fun onCafeSeleccionado(posicion: Int) {
        if (posicion >= 0 && posicion < cafes.size) {
            cafeSeleccionadoId = cafes[posicion].id
        }
    }

    override fun onVerDetallesClick() {
        if (cafeSeleccionadoId != -1) {
            view?.navegarADetalles(cafeSeleccionadoId)
        }
    }
}