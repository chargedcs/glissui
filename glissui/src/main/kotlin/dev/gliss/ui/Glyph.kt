package dev.gliss.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class Symbol {
    Mark, Search, Compose, Back, Close, Send, Contact, Photo, Delete, More, Settings,
    Call, CallFilled, Pin, Link, Wallpaper, Copy, Edit, Plus, Check, Gallery,
    Recents, Keypad, EndCall, EndCallFilled, Mic, MicOff, Speaker, Bluetooth, Pause, Play,
    Swap, Merge, AddCall, IncomingCall, OutgoingCall, MissedCall, BlockedCall,
    Voicemail, Backspace, Message, Info, Star, VolumeOff,
    Calculator, Converter, Graph, Function,
}

@Composable
fun Glyph(
    symbol: Symbol,
    label: String?,
    colour: Color = MaterialTheme.colorScheme.onSurface,
    size: Dp = 22.dp,
) {
    val semantics = if (label == null) Modifier else Modifier.semantics { contentDescription = label }
    Canvas(Modifier.size(size).then(semantics)) {
        val u = this.size.width / 24f
        fun pos(x: Float, y: Float) = Offset(x * u, y * u)
        val stroke = 1.8f * u
        fun line(x: Float, y: Float, xx: Float, yy: Float) =
            drawLine(colour, pos(x, y), pos(xx, yy), stroke, StrokeCap.Round)
        fun handsetPath(): Path = Path().apply {
            moveTo(6.6f * u, 4.4f * u)
            lineTo(9.1f * u, 4.4f * u)
            lineTo(10.3f * u, 8.2f * u)
            lineTo(8.3f * u, 9.8f * u)
            cubicTo(9.4f * u, 12.2f * u, 11.8f * u, 14.6f * u, 14.2f * u, 15.7f * u)
            lineTo(15.8f * u, 13.7f * u)
            lineTo(19.6f * u, 14.9f * u)
            lineTo(19.6f * u, 17.4f * u)
            cubicTo(19.6f * u, 19.0f * u, 18.2f * u, 20.1f * u, 16.5f * u, 19.9f * u)
            cubicTo(10.1f * u, 19.0f * u, 5.0f * u, 13.9f * u, 4.1f * u, 7.5f * u)
            cubicTo(3.9f * u, 5.8f * u, 5.0f * u, 4.4f * u, 6.6f * u, 4.4f * u)
            close()
        }
        when (symbol) {
            Symbol.Mark -> {
                drawOval(colour, pos(2.8f, 4f), Size(18.4f * u, 14f * u), style = Stroke(stroke))
                line(6f, 16f, 4.5f, 20.5f)
                line(4.5f, 20.5f, 10f, 18f)
                line(9f, 12f, 15f, 10f)
            }
            Symbol.Search -> {
                drawCircle(colour, 5.5f * u, pos(10.5f, 10.5f), style = Stroke(stroke))
                line(15f, 15f, 20f, 20f)
            }
            Symbol.Compose -> {
                drawRoundRect(colour, pos(4f, 6f), Size(14f * u, 14f * u), CornerRadius(3 * u), style = Stroke(stroke))
                rotate(-39f, pos(15f, 8f)) { line(11.5f, 8f, 21f, 8f) }
            }
            Symbol.Back -> {
                line(18f, 12f, 6f, 12f)
                line(6f, 12f, 11f, 7f)
                line(6f, 12f, 11f, 17f)
            }
            Symbol.Close -> {
                line(7f, 7f, 17f, 17f)
                line(17f, 7f, 7f, 17f)
            }
            Symbol.Delete -> {
                line(5f, 7f, 19f, 7f)
                line(9f, 7f, 10f, 4f)
                line(10f, 4f, 14f, 4f)
                line(14f, 4f, 15f, 7f)
                line(6.5f, 7f, 8f, 20f)
                line(8f, 20f, 16f, 20f)
                line(16f, 20f, 17.5f, 7f)
                line(12f, 11f, 12f, 16f)
            }
            Symbol.More -> {
                drawCircle(colour, 1.5f * u, pos(5f, 12f))
                drawCircle(colour, 1.5f * u, pos(12f, 12f))
                drawCircle(colour, 1.5f * u, pos(19f, 12f))
            }
            Symbol.Photo -> {
                drawRoundRect(colour, pos(3.5f, 5.5f), Size(17f * u, 13f * u),
                    cornerRadius = CornerRadius(3f * u), style = Stroke(stroke))
                drawCircle(colour, 1.5f * u, pos(8.5f, 10f))
                line(6f, 16f, 11f, 12f)
                line(11f, 12f, 14f, 15f)
                line(14f, 15f, 17f, 12f)
            }
            Symbol.Contact -> {
                drawCircle(colour, 3.2f * u, pos(12f, 7.5f), style = Stroke(stroke))
                drawArc(colour, 190f, 160f, false, pos(4f, 13f), Size(16f * u, 12f * u), style = Stroke(stroke, cap = StrokeCap.Round))
            }
            Symbol.Settings -> {
                drawCircle(colour, 6.9f * u, pos(12f, 12f), style = Stroke(stroke))
                drawCircle(colour, 2.4f * u, pos(12f, 12f), style = Stroke(stroke))
                for (angle in 0 until 360 step 45) {
                    rotate(angle.toFloat(), pos(12f, 12f)) { line(12f, 2.8f, 12f, 4.7f) }
                }
            }
            Symbol.Send -> {
                line(12f, 18f, 12f, 6f)
                line(12f, 6f, 7f, 11f)
                line(12f, 6f, 17f, 11f)
            }
            Symbol.Call -> {
                drawPath(handsetPath(), colour, style = Stroke(stroke, join = StrokeJoin.Round))
            }
            Symbol.CallFilled -> {
                drawPath(handsetPath(), colour)
            }
            Symbol.EndCall -> {
                rotate(135f, pos(12f, 12f)) {
                    drawPath(handsetPath(), colour, style = Stroke(stroke, join = StrokeJoin.Round))
                }
            }
            Symbol.EndCallFilled -> {
                rotate(135f, pos(12f, 12f)) {
                    drawPath(handsetPath(), colour)
                }
            }
            Symbol.Pin -> {
                rotate(40f, pos(12f, 12f)) {
                    line(8.2f, 5.2f, 15.8f, 5.2f)
                    line(9.6f, 5.2f, 8.8f, 12.2f)
                    line(14.4f, 5.2f, 15.2f, 12.2f)
                    line(6.8f, 12.2f, 17.2f, 12.2f)
                    line(12f, 12.2f, 12f, 20.2f)
                }
            }
            Symbol.Link -> {
                rotate(-45f, pos(12f, 12f)) {
                    drawRoundRect(colour, pos(3.2f, 9.0f), Size(8.4f * u, 6.0f * u), CornerRadius(3f * u), style = Stroke(stroke))
                    drawRoundRect(colour, pos(12.4f, 9.0f), Size(8.4f * u, 6.0f * u), CornerRadius(3f * u), style = Stroke(stroke))
                    line(8.6f, 12f, 15.4f, 12f)
                }
            }
            Symbol.Wallpaper -> {
                drawRoundRect(colour, pos(3.5f, 4.5f), Size(17f * u, 15f * u), CornerRadius(3.5f * u), style = Stroke(stroke))
                drawCircle(colour, 1.6f * u, pos(8.6f, 9.4f))
                line(5.2f, 16.4f, 9.8f, 12.2f)
                line(9.8f, 12.2f, 13.0f, 15.0f)
                line(13.0f, 15.0f, 16.2f, 11.4f)
                line(16.2f, 11.4f, 18.8f, 15.2f)
            }
            Symbol.Copy -> {
                drawRoundRect(colour, pos(8.5f, 8.5f), Size(11f * u, 11.5f * u), CornerRadius(2.5f * u), style = Stroke(stroke))
                val back = Path().apply {
                    moveTo(15.2f * u, 8.5f * u)
                    lineTo(15.2f * u, 6.0f * u)
                    cubicTo(15.2f * u, 4.9f * u, 14.3f * u, 4.0f * u, 13.2f * u, 4.0f * u)
                    lineTo(6.5f * u, 4.0f * u)
                    cubicTo(5.4f * u, 4.0f * u, 4.5f * u, 4.9f * u, 4.5f * u, 6.0f * u)
                    lineTo(4.5f * u, 13.5f * u)
                    cubicTo(4.5f * u, 14.6f * u, 5.4f * u, 15.5f * u, 6.5f * u, 15.5f * u)
                    lineTo(8.5f * u, 15.5f * u)
                }
                drawPath(back, colour, style = Stroke(stroke, cap = StrokeCap.Round, join = StrokeJoin.Round))
            }
            Symbol.Edit -> {
                val pencil = Path().apply {
                    moveTo(5.0f * u, 15.8f * u)
                    lineTo(15.4f * u, 5.4f * u)
                    lineTo(18.6f * u, 8.6f * u)
                    lineTo(8.2f * u, 19.0f * u)
                    lineTo(4.2f * u, 19.8f * u)
                    close()
                }
                drawPath(pencil, colour, style = Stroke(stroke, join = StrokeJoin.Round))
                line(13.6f, 7.2f, 16.8f, 10.4f)
            }
            Symbol.Plus -> {
                line(12f, 5.5f, 12f, 18.5f)
                line(5.5f, 12f, 18.5f, 12f)
            }
            Symbol.Check -> {
                line(5.5f, 12.5f, 10.0f, 17.0f)
                line(10.0f, 17.0f, 18.8f, 7.4f)
            }
            Symbol.Gallery -> {
                drawRoundRect(colour, pos(4f, 4f), Size(6.8f * u, 6.8f * u), CornerRadius(1.8f * u), style = Stroke(stroke))
                drawRoundRect(colour, pos(13.2f, 4f), Size(6.8f * u, 6.8f * u), CornerRadius(1.8f * u), style = Stroke(stroke))
                drawRoundRect(colour, pos(4f, 13.2f), Size(6.8f * u, 6.8f * u), CornerRadius(1.8f * u), style = Stroke(stroke))
                drawRoundRect(colour, pos(13.2f, 13.2f), Size(6.8f * u, 6.8f * u), CornerRadius(1.8f * u), style = Stroke(stroke))
            }
            Symbol.Recents -> {
                drawCircle(colour, 7.8f * u, pos(12f, 12f), style = Stroke(stroke))
                line(12f, 7.6f, 12f, 12.2f)
                line(12f, 12.2f, 15.6f, 14.3f)
            }
            Symbol.Keypad -> {
                val xs = listOf(6.8f, 12f, 17.2f)
                val ys = listOf(5.8f, 10.6f, 15.4f)
                for (y in ys) {
                    for (x in xs) {
                        drawCircle(colour, 1.55f * u, pos(x, y))
                    }
                }
                drawCircle(colour, 1.55f * u, pos(12f, 20f))
            }
            Symbol.Mic -> {
                drawRoundRect(colour, pos(9f, 3.8f), Size(6f * u, 10.2f * u), CornerRadius(3f * u), style = Stroke(stroke))
                drawArc(colour, 0f, 180f, false, pos(6f, 8.2f), Size(12f * u, 9.2f * u), style = Stroke(stroke, cap = StrokeCap.Round))
                line(12f, 17.4f, 12f, 20.5f)
                line(8.8f, 20.5f, 15.2f, 20.5f)
            }
            Symbol.MicOff -> {
                drawRoundRect(colour, pos(9f, 3.8f), Size(6f * u, 10.2f * u), CornerRadius(3f * u), style = Stroke(stroke))
                drawArc(colour, 0f, 180f, false, pos(6f, 8.2f), Size(12f * u, 9.2f * u), style = Stroke(stroke, cap = StrokeCap.Round))
                line(12f, 17.4f, 12f, 20.5f)
                line(8.8f, 20.5f, 15.2f, 20.5f)
                line(4.5f, 4.5f, 19.5f, 19.5f)
            }
            Symbol.Speaker -> {
                val cone = Path().apply {
                    moveTo(4.5f * u, 9.5f * u)
                    lineTo(8.2f * u, 9.5f * u)
                    lineTo(12.6f * u, 5.6f * u)
                    lineTo(12.6f * u, 18.4f * u)
                    lineTo(8.2f * u, 14.5f * u)
                    lineTo(4.5f * u, 14.5f * u)
                    close()
                }
                drawPath(cone, colour, style = Stroke(stroke, join = StrokeJoin.Round))
                drawArc(colour, -48f, 96f, false, pos(12.8f, 8.2f), Size(5.0f * u, 7.6f * u), style = Stroke(stroke, cap = StrokeCap.Round))
                drawArc(colour, -52f, 104f, false, pos(14.5f, 5.4f), Size(6.4f * u, 13.2f * u), style = Stroke(stroke, cap = StrokeCap.Round))
            }
            Symbol.VolumeOff -> {
                val cone = Path().apply {
                    moveTo(4.5f * u, 9.5f * u)
                    lineTo(8.2f * u, 9.5f * u)
                    lineTo(12.6f * u, 5.6f * u)
                    lineTo(12.6f * u, 18.4f * u)
                    lineTo(8.2f * u, 14.5f * u)
                    lineTo(4.5f * u, 14.5f * u)
                    close()
                }
                drawPath(cone, colour, style = Stroke(stroke, join = StrokeJoin.Round))
                line(16.0f, 9.2f, 20.4f, 14.8f)
                line(20.4f, 9.2f, 16.0f, 14.8f)
            }
            Symbol.Bluetooth -> {
                val rune = Path().apply {
                    moveTo(7.4f * u, 8.0f * u)
                    lineTo(16.8f * u, 15.8f * u)
                    lineTo(12f * u, 20.2f * u)
                    lineTo(12f * u, 3.8f * u)
                    lineTo(16.8f * u, 8.2f * u)
                    lineTo(7.4f * u, 16.0f * u)
                }
                drawPath(rune, colour, style = Stroke(stroke, cap = StrokeCap.Round, join = StrokeJoin.Round))
            }
            Symbol.Pause -> {
                line(8.8f, 6.0f, 8.8f, 18.0f)
                line(15.2f, 6.0f, 15.2f, 18.0f)
            }
            Symbol.Play -> {
                val tri = Path().apply {
                    moveTo(8.0f * u, 5.8f * u)
                    lineTo(18.6f * u, 12.0f * u)
                    lineTo(8.0f * u, 18.2f * u)
                    close()
                }
                drawPath(tri, colour, style = Stroke(stroke, join = StrokeJoin.Round))
            }
            Symbol.Swap -> {
                line(6f, 8.5f, 18f, 8.5f)
                line(14.5f, 5.2f, 18f, 8.5f)
                line(14.5f, 11.8f, 18f, 8.5f)
                line(18f, 15.5f, 6f, 15.5f)
                line(9.5f, 12.2f, 6f, 15.5f)
                line(9.5f, 18.8f, 6f, 15.5f)
            }
            Symbol.Merge -> {
                line(12f, 19.5f, 12f, 12f)
                line(12f, 12f, 7f, 6.2f)
                line(12f, 12f, 17f, 6.2f)
                line(5.2f, 9.2f, 7f, 6.2f)
                line(10.2f, 6.2f, 7f, 6.2f)
                line(13.8f, 6.2f, 17f, 6.2f)
                line(18.8f, 9.2f, 17f, 6.2f)
            }
            Symbol.AddCall -> {
                line(11.5f, 5.5f, 11.5f, 18.5f)
                line(5.0f, 12f, 18.0f, 12f)
            }
            Symbol.IncomingCall -> {
                line(17.8f, 6.2f, 6.8f, 17.2f)
                line(6.8f, 10.6f, 6.8f, 17.2f)
                line(13.4f, 17.2f, 6.8f, 17.2f)
            }
            Symbol.OutgoingCall -> {
                line(6.2f, 17.8f, 17.2f, 6.8f)
                line(10.6f, 6.8f, 17.2f, 6.8f)
                line(17.2f, 13.4f, 17.2f, 6.8f)
            }
            Symbol.MissedCall -> {
                line(6.0f, 8.2f, 12.2f, 14.4f)
                line(12.2f, 14.4f, 18.2f, 8.4f)
                line(12.6f, 8.4f, 18.2f, 8.4f)
                line(18.2f, 14.0f, 18.2f, 8.4f)
            }
            Symbol.BlockedCall -> {
                drawCircle(colour, 7.6f * u, pos(12f, 12f), style = Stroke(stroke))
                line(6.8f, 17.2f, 17.2f, 6.8f)
            }
            Symbol.Voicemail -> {
                drawCircle(colour, 3.6f * u, pos(7.2f, 12f), style = Stroke(stroke))
                drawCircle(colour, 3.6f * u, pos(16.8f, 12f), style = Stroke(stroke))
                line(7.2f, 15.6f, 16.8f, 15.6f)
            }
            Symbol.Backspace -> {
                val body = Path().apply {
                    moveTo(9.2f * u, 6.2f * u)
                    lineTo(19.6f * u, 6.2f * u)
                    lineTo(19.6f * u, 17.8f * u)
                    lineTo(9.2f * u, 17.8f * u)
                    lineTo(4.0f * u, 12.0f * u)
                    close()
                }
                drawPath(body, colour, style = Stroke(stroke, join = StrokeJoin.Round))
                line(11.8f, 9.6f, 16.4f, 14.4f)
                line(16.4f, 9.6f, 11.8f, 14.4f)
            }
            Symbol.Message -> {
                drawRoundRect(colour, pos(3.6f, 4.8f), Size(16.8f * u, 12.2f * u), CornerRadius(3.5f * u), style = Stroke(stroke))
                line(7.5f, 17.0f, 5.2f, 20.2f)
                line(5.2f, 20.2f, 11.2f, 17.0f)
            }
            Symbol.Info -> {
                drawCircle(colour, 7.8f * u, pos(12f, 12f), style = Stroke(stroke))
                drawCircle(colour, 1.1f * u, pos(12f, 8.2f))
                line(12f, 11.4f, 12f, 16.4f)
            }
            Symbol.Star -> {
                val star = Path().apply {
                    moveTo(12f * u, 4.2f * u)
                    lineTo(14.3f * u, 9.4f * u)
                    lineTo(19.9f * u, 9.9f * u)
                    lineTo(15.6f * u, 13.7f * u)
                    lineTo(16.9f * u, 19.2f * u)
                    lineTo(12f * u, 16.3f * u)
                    lineTo(7.1f * u, 19.2f * u)
                    lineTo(8.4f * u, 13.7f * u)
                    lineTo(4.1f * u, 9.9f * u)
                    lineTo(9.7f * u, 9.4f * u)
                    close()
                }
                drawPath(star, colour, style = Stroke(stroke, join = StrokeJoin.Round))
            }
            Symbol.Calculator -> {
                drawRoundRect(colour, pos(4.8f, 3.5f), Size(14.4f * u, 17f * u), CornerRadius(3.0f * u), style = Stroke(stroke))
                drawRoundRect(colour, pos(7.6f, 6.4f), Size(8.8f * u, 3.4f * u), CornerRadius(1.0f * u), style = Stroke(stroke * 0.85f))
                drawCircle(colour, 1.35f * u, pos(8.9f, 13.3f))
                drawCircle(colour, 1.35f * u, pos(15.1f, 13.3f))
                drawCircle(colour, 1.35f * u, pos(8.9f, 17.2f))
                drawCircle(colour, 1.35f * u, pos(15.1f, 17.2f))
            }
            Symbol.Converter -> {
                line(4.5f, 8.6f, 19.5f, 8.6f)
                line(15.6f, 5.0f, 19.5f, 8.6f)
                line(15.6f, 12.2f, 19.5f, 8.6f)
                line(19.5f, 15.4f, 4.5f, 15.4f)
                line(8.4f, 11.8f, 4.5f, 15.4f)
                line(8.4f, 19.0f, 4.5f, 15.4f)
            }
            Symbol.Graph -> {
                line(4.6f, 4.4f, 4.6f, 19.4f)
                line(4.6f, 19.4f, 19.8f, 19.4f)
                val curve = Path().apply {
                    moveTo(6.6f * u, 16.0f * u)
                    cubicTo(9.4f * u, 7.0f * u, 12.4f * u, 17.4f * u, 18.8f * u, 6.6f * u)
                }
                drawPath(curve, colour, style = Stroke(stroke, cap = StrokeCap.Round, join = StrokeJoin.Round))
            }
            Symbol.Function -> {
                val fPath = Path().apply {
                    moveTo(15.4f * u, 5.6f * u)
                    cubicTo(13.2f * u, 4.6f * u, 11.6f * u, 5.8f * u, 10.9f * u, 8.8f * u)
                    lineTo(9.0f * u, 16.8f * u)
                    cubicTo(8.5f * u, 18.8f * u, 7.2f * u, 19.8f * u, 5.6f * u, 19.1f * u)
                }
                drawPath(fPath, colour, style = Stroke(stroke, cap = StrokeCap.Round))
                line(6.8f, 11.4f, 13.8f, 11.4f)
                line(15.0f, 13.4f, 19.2f, 18.4f)
                line(19.2f, 13.4f, 15.0f, 18.4f)
            }
        }
    }
}
