package dev.gliss.ui

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle

private val AvatarHues = listOf(
    Color(0xFF93D9CB),
    Color(0xFF99BCED),
    Color(0xFFCAB7EA),
    Color(0xFFFFCAA8),
    Color(0xFFA5D7EA),
)

private val AvatarInk = Color(0xFF13293B)

fun avatarHueFor(key: String): Color = AvatarHues[(key.hashCode() and Int.MAX_VALUE) % AvatarHues.size]

@Composable
fun AvatarCircle(
    avatarKey: String,
    title: String,
    photo: Bitmap?,
    modifier: Modifier = Modifier,
    fallbackToPersonGlyph: Boolean = false,
    contentDescription: String = "Contact photo",
    initialsStyle: TextStyle = MaterialTheme.typography.titleMedium,
) {
    val hue = remember(avatarKey) { avatarHueFor(avatarKey) }
    Box(
        modifier.clip(CircleShape)
            .background(Brush.linearGradient(listOf(hue, hue.copy(alpha = 0.61f)))),
        contentAlignment = Alignment.Center,
    ) {
        if (photo != null) {
            val image = remember(photo) { photo.asImageBitmap() }
            Image(
                image,
                contentDescription,
                Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                filterQuality = FilterQuality.High,
            )
        } else if (fallbackToPersonGlyph) {
            Glyph(Symbol.Contact, null, AvatarInk)
        } else {
            val initials = remember(title) {
                title.split(' ').filter { it.isNotBlank() }.take(2)
                    .joinToString("") { it.take(1).uppercase() }
            }
            if (initials.isBlank()) {
                Glyph(Symbol.Contact, null, AvatarInk)
            } else {
                Text(initials, color = AvatarInk, style = initialsStyle)
            }
        }
    }
}
