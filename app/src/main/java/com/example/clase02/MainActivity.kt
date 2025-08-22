package com.example.clase02

import android.os.Bundle
import android.view.View
import android.widget.*
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val scrollRoot = findViewById<ScrollView>(R.id.scrollRoot)
        val sectionUsuarios = findViewById<LinearLayout>(R.id.sectionUsuarios)
        val sectionProductos = findViewById<LinearLayout>(R.id.sectionProductos)

        val spinnerCategoria = findViewById<Spinner>(R.id.spinnerCategoria)
        val categorias = arrayOf("Electrónicos", "Ropa", "Hogar", "Deportes", "Libros", "Otros")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categorias)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategoria.adapter = adapter

        val txtNombreUsuario = findViewById<TextInputEditText>(R.id.txtNombreUsuario)
        val txtCorreoUsuario = findViewById<TextInputEditText>(R.id.txtCorreoUsuario)
        val txtPasswordUsuario = findViewById<TextInputEditText>(R.id.txtPasswordUsuario)
        val generoMasculino = findViewById<RadioButton>(R.id.rbMasculino)
        val chkTerminosUsuario = findViewById<CheckBox>(R.id.chkTerminosUsuario)
        val btnRegistrarUsuario = findViewById<Button>(R.id.btnRegistrarUsuario)

        val txtNombreProducto = findViewById<TextInputEditText>(R.id.txtNombreProducto)
        val txtPrecio = findViewById<TextInputEditText>(R.id.txtPrecio)
        val chkDisponibilidad = findViewById<CheckBox>(R.id.chkDisponibilidad)
        val btnGuardarProducto = findViewById<Button>(R.id.btnGuardarProducto)
        val btnRegresarUsuarios = findViewById<Button>(R.id.btnRegresarUsuarios)

        btnRegistrarUsuario.setOnClickListener {
            if (validarFormularioUsuario()) {
                val genero = if (generoMasculino.isChecked) "Masculino" else "Femenino"
                val mensaje =
                        "Usuario registrado:\n" +
                                "Nombre: ${txtNombreUsuario.text}\n" +
                                "Correo: ${txtCorreoUsuario.text}\n" +
                                "Género: $genero"
                Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
                limpiarFormularioUsuario()

                sectionUsuarios.visibility = View.GONE
                sectionProductos.visibility = View.VISIBLE
                sectionProductos.post { scrollRoot.smoothScrollTo(0, sectionProductos.top) }
            }
        }

        btnRegresarUsuarios.setOnClickListener {
            sectionProductos.visibility = View.GONE
            sectionUsuarios.visibility = View.VISIBLE
            sectionUsuarios.post { scrollRoot.smoothScrollTo(0, 0) }
        }

        btnGuardarProducto.setOnClickListener {
            if (validarFormularioProducto()) {
                val categoria = spinnerCategoria.selectedItem.toString()
                val disponibilidad =
                        if (chkDisponibilidad.isChecked) "Disponible" else "No disponible"
                val mensaje =
                        "Producto guardado:\n" +
                                "Nombre: ${txtNombreProducto.text}\n" +
                                "Precio: $${txtPrecio.text}\n" +
                                "Categoría: $categoria\n" +
                                "Estado: $disponibilidad"
                Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
                limpiarFormularioProducto()
            }
        }
    }

    private fun validarFormularioUsuario(): Boolean {
        val txtNombreUsuario = findViewById<TextInputEditText>(R.id.txtNombreUsuario)
        val txtCorreoUsuario = findViewById<TextInputEditText>(R.id.txtCorreoUsuario)
        val txtPasswordUsuario = findViewById<TextInputEditText>(R.id.txtPasswordUsuario)
        val chkTerminosUsuario = findViewById<CheckBox>(R.id.chkTerminosUsuario)

        if (txtNombreUsuario.text.isNullOrBlank()) {
            Toast.makeText(this, "Por favor ingrese el nombre", Toast.LENGTH_SHORT).show()
            return false
        }
        if (txtCorreoUsuario.text.isNullOrBlank()) {
            Toast.makeText(this, "Por favor ingrese el correo", Toast.LENGTH_SHORT).show()
            return false
        }
        if (txtPasswordUsuario.text.isNullOrBlank()) {
            Toast.makeText(this, "Por favor ingrese la contraseña", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!chkTerminosUsuario.isChecked) {
            Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_SHORT)
                    .show()
            return false
        }
        return true
    }

    private fun validarFormularioProducto(): Boolean {
        val txtNombreProducto = findViewById<TextInputEditText>(R.id.txtNombreProducto)
        val txtPrecio = findViewById<TextInputEditText>(R.id.txtPrecio)

        if (txtNombreProducto.text.isNullOrBlank()) {
            Toast.makeText(this, "Por favor ingrese el nombre del producto", Toast.LENGTH_SHORT)
                    .show()
            return false
        }
        if (txtPrecio.text.isNullOrBlank()) {
            Toast.makeText(this, "Por favor ingrese el precio", Toast.LENGTH_SHORT).show()
            return false
        }
        try {
            txtPrecio.text.toString().toDouble()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Por favor ingrese un precio válido", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun limpiarFormularioUsuario() {
        findViewById<TextInputEditText>(R.id.txtNombreUsuario).text?.clear()
        findViewById<TextInputEditText>(R.id.txtCorreoUsuario).text?.clear()
        findViewById<TextInputEditText>(R.id.txtPasswordUsuario).text?.clear()
        findViewById<RadioButton>(R.id.rbMasculino).isChecked = true
        findViewById<CheckBox>(R.id.chkTerminosUsuario).isChecked = false
    }

    private fun limpiarFormularioProducto() {
        findViewById<TextInputEditText>(R.id.txtNombreProducto).text?.clear()
        findViewById<TextInputEditText>(R.id.txtPrecio).text?.clear()
        findViewById<Spinner>(R.id.spinnerCategoria).setSelection(0)
        findViewById<CheckBox>(R.id.chkDisponibilidad).isChecked = false
    }
}
