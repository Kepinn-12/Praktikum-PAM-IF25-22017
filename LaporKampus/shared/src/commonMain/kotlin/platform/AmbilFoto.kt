package platform

import androidx.compose.runtime.Composable

@Composable
expect fun rememberAmbilFoto(hasil: (String?) -> Unit): () -> Unit
