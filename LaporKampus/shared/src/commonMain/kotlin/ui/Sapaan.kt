package ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp
import laporkampus.shared.generated.resources.Res

@Composable
fun SapaanPelapor(name : String){
    Text(
        text = "Halo, $name",
        fontSize = 24.sp
    )
}

@Composable
fun App(){
    SapaanPelapor("kevin")
}