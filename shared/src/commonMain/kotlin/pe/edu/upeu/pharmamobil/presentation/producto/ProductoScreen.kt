package pe.edu.upeu.pharmamobil.presentation.producto

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pe.edu.upeu.pharmamobil.domain.model.Producto

@Composable
fun ProductoScreen() {

    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "PHARMAMOBIL"
        )

        Text(
            text = "Registro de Producto"
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = {
                Text("Nombre del producto")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            label = {
                Text("Precio")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = stock,
            onValueChange = { stock = it },
            label = {
                Text("Stock")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {

                when {
                    nombre.isBlank() -> {
                        mensaje = "Ingrese nombre del producto"
                    }

                    precio.toDoubleOrNull() == null ||
                            precio.toDoubleOrNull()!! <= 0 -> {
                        mensaje = "Ingrese precio válido"
                    }

                    stock.toIntOrNull() == null ||
                            stock.toIntOrNull()!! < 0 -> {
                        mensaje = "El stock no puede ser negativo"
                    }

                    else -> {

                        val producto = Producto(
                            id = 0L,
                            nombre = nombre,
                            precio = precio.toDouble(),
                            stock = stock.toInt()
                        )

                        mensaje = "Producto \"${producto.nombre}\" registrado correctamente"

                        nombre = ""
                        precio = ""
                        stock = ""
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("REGISTRAR")
        }

        Text(
            text = mensaje
        )
    }
}