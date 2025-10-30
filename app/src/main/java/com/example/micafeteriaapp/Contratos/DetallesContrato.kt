package com.example.micafeteriaapp.Contratos

import com.example.micafeteriaapp.Modelos.VariedadCafe

interface DetallesContrato {

    interface View {
        fun mostrarDetallesCafe(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }


    interface Presenter {
        fun cargarDetalles(cafeId: Int)
        fun onCantidadCambiada(cantidadTexto: String)
    }
}