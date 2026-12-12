package cl.duoc.hectaria.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import cl.duoc.hectaria.model.Necesidad
import cl.duoc.hectaria.viewmodel.InicioViewModel
import cl.duoc.hectaria.ui.theme.NaranjoPendiente
import cl.duoc.hectaria.ui.theme.TextoSecundario
import cl.duoc.hectaria.ui.theme.VerdeClaro
import cl.duoc.hectaria.ui.theme.VerdePrincipal

@Composable
fun Inicio(navController: NavController, viewModel: InicioViewModel = viewModel()) {

    LaunchedEffect(Unit) {
        viewModel.cargar()
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        // saludo con descripcion segun el tipo de usuario
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = VerdePrincipal,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Hola, ${viewModel.nombre}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = if (viewModel.tipo == "prestador")
                        "Tu perfil se publica en el catálogo. Completa tus servicios y cobertura en Perfil para aparecer en las búsquedas de los productores."
                    else
                        "Aquí ves las necesidades que has publicado. Publica una nueva y te mostraremos los prestadores que mejor calzan.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }

        if (viewModel.tipo != "prestador") {
            Text(
                text = "Mis solicitudes",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp)
            )
        }

        if (viewModel.tipo == "prestador") {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.Build,
                    contentDescription = null,
                    tint = VerdePrincipal,
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("Tu catálogo está listo para ser encontrado", style = MaterialTheme.typography.titleMedium)
                Text("Mientras más completo tu perfil, mejor será tu compatibilidad.", color = TextoSecundario, textAlign = TextAlign.Center)
            }
        } else if (viewModel.necesidades.isEmpty()) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.List,
                    contentDescription = null,
                    tint = VerdePrincipal,
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("Aún no publicas necesidades", style = MaterialTheme.typography.titleMedium)
                Text("Toca el botón de abajo para publicar la primera.", color = TextoSecundario, textAlign = TextAlign.Center)
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(viewModel.necesidades) { necesidad ->
                    TarjetaNecesidad(necesidad)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (viewModel.tipo == "prestador") {
                    navController.navigate("perfil")
                } else {
                    navController.navigate("nueva_necesidad")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (viewModel.tipo == "prestador") "Completar mi perfil" else "Publicar una necesidad")
        }
    }
}

@Composable
fun TarjetaNecesidad(necesidad: Necesidad) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "${necesidad.cultivo} - ${necesidad.servicio}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                EtiquetaEstado(necesidad.estado)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Place, contentDescription = null, tint = TextoSecundario, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${necesidad.superficie} hectáreas · ${necesidad.zona}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextoSecundario
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.DateRange, contentDescription = null, tint = TextoSecundario, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Fecha estimada: ${necesidad.fecha}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextoSecundario
                )
            }
        }
    }
}

@Composable
fun EtiquetaEstado(estado: String) {
    val fondo = when (estado) {
        "activa" -> VerdeClaro
        "en revisión" -> Color(0xFFFFF3E0)
        else -> Color(0xFFEEEEEE)
    }
    val colorTexto = when (estado) {
        "activa" -> VerdePrincipal
        "en revisión" -> NaranjoPendiente
        else -> TextoSecundario
    }
    Surface(shape = RoundedCornerShape(12.dp), color = fondo) {
        Text(
            text = estado,
            style = MaterialTheme.typography.labelMedium,
            color = colorTexto,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}
