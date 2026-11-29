package ui

import Model.Laporan
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.OutlinedButton



@Composable
fun ContohKomponen(laporan: Laporan){
    Column{
        Text( laporan.judul, fontWeight = FontWeight.Bold,
            maxLines = 1, overflow = TextOverflow.Ellipsis)
        Button(onClick = {}){
            Text("Kirim Laporan")
        }
        OutlinedButton(onClick = {}) {
            Text("simpan draf")
        }
        TextButton(onClick = {}){
            Text("Batal")
        }

    }
}

