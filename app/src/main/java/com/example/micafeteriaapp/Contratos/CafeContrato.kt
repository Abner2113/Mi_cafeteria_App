package com.example.micafeteriaapp.Contratos

import com.example.micafeteriaapp.Modelos.VariedadCafe

interface CafeContrato {
    interface Modelo
    {
        fun obtenerVariedadCafe() : List<VariedadCafe>
        fun obtenerCafePorId(Id : Int) : VariedadCafe?
    }

    interface View {
        fun mostrarNombresCafes(nombres: List<String>)
        fun navegarADetalles(cafeId: Int)
    }

    interface Presenter {
        fun cargarCafes()
        fun onCafeSeleccionado(posicion: Int)
        fun onVerDetallesClick()
    }
}