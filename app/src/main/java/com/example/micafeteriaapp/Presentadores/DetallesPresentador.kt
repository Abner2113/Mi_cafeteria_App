package com.example.micafeteriaapp.Presentadores

import com.example.micafeteriaapp.Contratos.CafeContrato
import com.example.micafeteriaapp.Contratos.DetallesContrato
import com.example.micafeteriaapp.Modelos.CafeModelo
import com.example.micafeteriaapp.Modelos.VariedadCafe

class DetallesPresentador (private var view : DetallesContrato.View) : DetallesContrato.Presenter {

    private val modelo : CafeContrato.Modelo = CafeModelo()

    private var cafeActual: VariedadCafe? = null

    override fun cargarDetalles(cafeId: Int) {
        cafeActual = modelo.obtenerCafePorId(cafeId)

        cafeActual?.let {
            cafe -> view?.mostrarDetallesCafe(cafe)
        }
    }

    override fun onCantidadCambiada(cantidadTexto: String) {
        val cafe = cafeActual ?: return

        if (cantidadTexto.isEmpty()) {
            view?.mostrarTotal("$0.00")
            view?.ocultarError()
            return
        }

        val cantidad = cantidadTexto.toIntOrNull() ?: 0

        if (cantidad > cafe.stock) {
            view?.mostrarError("Stock insuficiente. Máximo: ${cafe.stock}")
            view?.mostrarTotal("$0.00")
        } else {
            view?.ocultarError()
            val total = cantidad * cafe.precio
            view?.mostrarTotal(String.format("$%.2f", total))
        }
    }
}