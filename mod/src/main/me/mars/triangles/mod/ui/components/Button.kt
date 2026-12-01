package me.mars.triangles.mod.ui.components

import androidx.compose.runtime.Composable
import app.cash.redwood.Modifier
import arc.scene.style.Drawable
import arc.scene.ui.layout.Scl
import me.mars.maple.ui.Button
import me.mars.maple.ui.Image
import me.mars.maple.ui.Label
import me.mars.maple.ui.Row

@Composable
fun Button(text: String, icon: Drawable, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val imageSize = icon.imageSize() / Scl.scl(1f)
    Button(onClick, modifier = modifier) {
        Row {
            Image(icon, modifier = Modifier.sizeIn(imageSize, imageSize, imageSize, imageSize))
            Label(text)
        }
    }
}