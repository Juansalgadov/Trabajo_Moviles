package cl.duoc.hectaria.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cl.duoc.hectaria.ui.theme.TextoSecundario
import cl.duoc.hectaria.ui.theme.VerdePrincipal

// texto corto de ayuda que va bajo el titulo de cada pantalla
@Composable
fun DescripcionPantalla(texto: String, centrado: Boolean = false) {
    Text(
        text = texto,
        textAlign = if (centrado) TextAlign.Center else TextAlign.Start,
        style = MaterialTheme.typography.bodyMedium,
        color = TextoSecundario,
        modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
    )
}

// fila con icono para mostrar un dato del prestador
@Composable
fun FilaDato(icono: ImageVector, texto: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 3.dp)
    ) {
        Icon(icono, contentDescription = null, tint = VerdePrincipal, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(texto, style = MaterialTheme.typography.bodyMedium)
    }
}
