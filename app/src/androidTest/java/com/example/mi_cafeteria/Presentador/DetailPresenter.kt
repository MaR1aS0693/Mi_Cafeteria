package com.example.mi_cafeteria.Presentador

import com.example.mi_cafeteria.Contrato.ContratosCafeteria
import com.example.mi_cafeteria.modelos.VariedadCafe
import java.text.NumberFormat
import java.util.Locale

class DetailPresenter(

    private val view: ContratosCafeteria.DetailView,
    private val model: ContratosCafeteria.CafeteriaModel
) : ContratosCafeteria.DetailPresenter {

    private var cafeSeleccionado: VariedadCafe? = null

    override fun iniciarCargaDetalles(idCafe: Int) {

        cafeSeleccionado = model.obtenerVariedadPorId(idCafe)

        cafeSeleccionado?.let { cafe ->

            view.mostrarDetallesCafe(cafe.nombre, cafe.descripcion, cafe.precio, cafe.stock)
        }

        view.mostrarTotalAPagar(formatearMoneda(0.0))
        view.ocultarErrorStock()
    }



    override fun onCantidadCambiada(cantidadStr: String) {
        val cafe = cafeSeleccionado ?: return

        val cantidad = try {
            cantidadStr.toInt()
        } catch (e: NumberFormatException) {
            0
        }


        if (cantidad <= 0) {
            view.ocultarErrorStock()
            view.mostrarTotalAPagar(formatearMoneda(0.0))
            return
        }

        if (cantidad > cafe.stock) {



            view.mostrarErrorStock("Stock insuficiente. Máximo: ${cafe.stock}")


            view.mostrarTotalAPagar(formatearMoneda(0.0))
        } else {



            val total = cantidad * cafe.precio


            view.ocultarErrorStock()


            view.mostrarTotalAPagar(formatearMoneda(total))
        }
    }

    private fun formatearMoneda(monto: Double): String {
        val format: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "US"))
        return format.format(monto)
    }
}