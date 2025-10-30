package com.example.mi_cafeteria.Vistas

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mi_cafeteria.R
import com.example.mi_cafeteria.Contrato.ContratosCafeteria
import com.example.mi_cafeteria.modelos.CafeteriaRepositorio
import com.example.mi_cafeteria.Presentador.DetailPresenter
import com.example.mi_cafeteria.R.id.et_cantidad


abstract class DetailActivity : AppCompatActivity(), ContratosCafeteria.DetailView {


    abstract val intent: Any
    private lateinit var presenter: ContratosCafeteria.DetailPresenter


    private lateinit var tvNombre: TextView
    private lateinit var tvDescripcion: TextView
    private lateinit var tvPrecio: TextView
    private lateinit var tvStock: TextView
    private lateinit var etCantidad: EditText
    private lateinit var tvTotalPagarMonto: TextView
    private lateinit var tvErrorStock: TextView


    companion object {
        const val EXTRA_CAFE_ID = "extra_cafe_id"
    }


    fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)


        tvNombre = findViewById(R.id.tv_nombre)
        tvDescripcion = findViewById(R.id.tv_descripcion)
        tvPrecio = findViewById(R.id.tv_precio)
        tvStock = findViewById(R.id.tv_stock)
        etCantidad = findViewById(et_cantidad) as EditText
        tvTotalPagarMonto = findViewById(R.id.tv_total_pagar_monto)
        tvErrorStock = findViewById(R.id.tv_error_stock)


        presenter = DetailPresenter(this, CafeteriaRepositorio())


        val idCafe = intent.getIntExtra(EXTRA_CAFE_ID, -1)
        if (idCafe != -1) {
            presenter.iniciarCargaDetalles(idCafe) // Llama al Presenter [cite: 61]
        } else {
            Toast.makeText(this, "Error: ID de café no encontrado", Toast.LENGTH_LONG).show()
            finish()
        }


        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

                presenter.onCantidadCambiada(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    abstract fun findViewById(tvNombre: Int): TextView


    override fun mostrarDetallesCafe(nombre: String, descripcion: String, precio: Double, stock: Int) {
        tvNombre.text = nombre
        tvDescripcion.text = descripcion
        tvPrecio.text = "Precio unitario: \$${String.format("%.2f", precio)}"
        tvStock.text = "Stock disponible: $stock unidades"
    }


    override fun mostrarTotalAPagar(total: String) {
        tvTotalPagarMonto.text = total
        tvTotalPagarMonto.setTextColor(Color.BLACK)
    }


    override fun mostrarErrorStock(mensaje: String) {
        tvErrorStock.text = mensaje
        tvErrorStock.visibility = View.VISIBLE

        tvTotalPagarMonto.setTextColor(Color.RED)
    }


    override fun ocultarErrorStock() {
        tvErrorStock.visibility = View.GONE
    }
}

private fun Any.getIntExtra(extraCafeId: String, i: Int) {
    TODO("Not yet implemented")
}
