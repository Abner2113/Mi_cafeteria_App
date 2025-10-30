package com.example.micafeteriaapp.Modelos

import com.example.micafeteriaapp.Contratos.CafeContrato

class CafeModelo : CafeContrato.Modelo {
    override fun obtenerVariedadCafe(): List<VariedadCafe> {
        return listOf(
            VariedadCafe(1, "Expreso Americano", "Clasico cafe americano, suave y aromatico", 2.50, 100),
            VariedadCafe(2, "Latte Macchiato", "Leche manchada con un toque de espresso", 3.50, 80),
            VariedadCafe(3, "Mocha", "Deliciosa mezcla de espresso y leche vaporizada", 4.00, 60),
            VariedadCafe(4, "Cappuccino", "Expresso, leche vaporizada y abundante espuma", 3.25, 75),
            VariedadCafe(5, "Cold Brew", "Infucion de cafe en frio durante 12 horas, intenso y bajo en acidez", 4.50, 50),
            VariedadCafe(6, "Caramel Frappé", "Bebida helada de cafe, leche, hielo y sirope de caramelo", 5.00, 40),
            VariedadCafe(7, "Geisha de panamá", "Variedad exotica de alta puntuacion, notas florales y afrutadas", 8.00, 15),
            VariedadCafe(8, "Bourbon Rojo", "Cafe de origen unico, cuerpo medio y notas a frutos rojos", 5.50, 30),
            VariedadCafe(9, "Kopi Luwak", "El café mas exotico de indonecia, procesado por civetas", 15.00, 10),
            VariedadCafe(10, "Ristretto", "Un espresso corto y mucho mas concentrado, sabor intenso", 2.25, 90)
        )
    }

    override fun obtenerCafePorId(Id: Int): VariedadCafe? {
        return obtenerVariedadCafe().find { it.id == Id }
    }
}