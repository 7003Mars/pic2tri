package me.mars.triangles.mod.ui.components

import androidx.compose.runtime.Composable
import app.cash.redwood.Modifier
import me.mars.maple.schema.compose.ColumnScope
import me.mars.maple.ui.Column
import me.mars.maple.ui.Label
import me.mars.maple.ui.TextField
import me.mars.triangles.mod.PicToTri.bundle
import me.mars.triangles.mod.ui.model.SelectedFile
import mindustry.gen.Icon

@Composable
// TODO Requiring a specific Scope just to set the fill modifier seems a bit wonky. See if anything can be changed in maple.
fun ColumnScope.ImagePicker(
    file: SelectedFile?,
    showFilePicker: () -> Unit,
    onFileRenamed: (String) -> Unit
) {
    Column(modifier = Modifier.fill(fillY = false)) {
        Button(bundle("select-image"), icon = Icon.uploadSmall, onClick = showFilePicker, modifier = Modifier.fill(fillY = false))
        if (file != null) {
            Label(bundle("name-field"))
            TextField(file.name, onFileRenamed, modifier = Modifier.fill(fillY = false))
        }
    }
}