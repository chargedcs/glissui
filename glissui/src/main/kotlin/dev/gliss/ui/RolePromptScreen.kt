package dev.gliss.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RolePromptScreen(
    appName: String,
    message: String,
    actionLabel: String,
    available: Boolean,
    onRequestRole: () -> Unit,
) {
    val colours = MaterialTheme.colorScheme
    val type = MaterialTheme.typography
    Box(
        Modifier.fillMaxSize().background(colours.background).padding(28.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(Modifier.widthIn(max = 360.dp), verticalArrangement = Arrangement.spacedBy(17.dp)) {
            Text(appName, color = colours.onBackground, style = type.displaySmall)
            Text(
                message,
                color = colours.onSurfaceVariant,
                style = type.bodyLarge,
            )
            if (available) {
                Button(onClick = onRequestRole, modifier = Modifier.fillMaxWidth(), shape = GlassPill) {
                    Text(actionLabel)
                }
            }
        }
    }
}
