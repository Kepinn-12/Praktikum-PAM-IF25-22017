package platform

import androidx.compose.runtime.Composable

@Composable
actual fun rememberAmbilFoto(hasil: (String?) -> Unit): () -> Unit = {
    hasil(null)
}
