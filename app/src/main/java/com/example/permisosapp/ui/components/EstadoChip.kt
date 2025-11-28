// ui/components/EstadoChip.kt
package com.example.permisosapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.permisosapp.ui.theme.*

@Composable
fun EstadoChip(estado: String) {
    val (bg, text, label) = when (estado) {
        "A" -> Triple(StatusActiveBg, StatusActiveText, "ACTIVO (A)")
        "I" -> Triple(StatusInactiveBg, StatusInactiveText, "INACTIVO (I)")
        "*" -> Triple(StatusDeletedBg, StatusDeletedText, "ELIMINADO (*)")
        else -> Triple(StatusInactiveBg, StatusInactiveText, estado)
    }

    Text(
        text = label,
        color = text,
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier
            .background(bg, shape = MaterialTheme.shapes.small)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}
