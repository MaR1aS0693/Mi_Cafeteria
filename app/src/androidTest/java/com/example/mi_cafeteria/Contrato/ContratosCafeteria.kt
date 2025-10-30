package com.example.mi_cafeteria.Contrato

import androidx.compose.material3.FabPosition
import com.example.mi_cafeteria.modelos.VariedadCafe


interface ContratosCafeteria {

    interface MainView{
        fun mostrarListaCafe(nombres: List<String>)
        fun navegarADetalles(idCafe : Int)
    }

    interface MainPresenter{

        fun iniciarCargaDeCafes()
        fun onCafesSeleccionado(position: Int)
        fun onVerDetallesClicked()
    }

    interface DetailView{
        fun mostrarDetallesCafe(nombre: String, descripcion: String, precio: Double, stock: Int)
        fun mostrarTotalAPagar(total: String)
        fun mostrarErrorStock(mensaje: String)
        fun ocultarErrorStock()
        fun setContentView(activityDetail: Any)
    }

    interface DetailPresenter {
        fun iniciarCargaDetalles(idCafe: Int)
        fun onCantidadCambiada(cantidad: String)
    }

    interface CafeteriaModel {
        fun obtenerTodasLasVariedades(): List<VariedadCafe>
        fun obtenerVariedadPorId(idCafe: Int): VariedadCafe?
    }


}