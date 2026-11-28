package tugas4.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import org.jetbrains.compose.resources.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.border


import tugas4.data.ProfileUiState
import tugas4.viewmodel.ProfileViewModel
import myapplication.shared.generated.resources.Res
import myapplication.shared.generated.resources.foto_profil



val SoftGreen = Color(0xFF05AD3E)
val green = Color(0xFF599062)

@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    viewModel: ProfileViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Switch Dark Mode
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Dark Mode", fontFamily = FontFamily.SansSerif)
            Switch(
                checked = uiState.isDarkMode,
                onCheckedChange = { viewModel.toggleDarkMode(it) }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Box(contentAlignment = Alignment.BottomEnd)
        {
            Image(
                painter = painterResource(Res.drawable.foto_profil),
                contentDescription = "Foto Profil",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(130.dp)
                    .clip(CircleShape)
                    .border(1.dp, if (uiState.isDarkMode)Color.White else Color.Black, CircleShape)
            )
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF03BA47))
                    .border(2.dp, Color.Black, CircleShape)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (uiState.isEditing) {
            LabeledTextField(label = "Nama", value = uiState.name, onValueChange = { viewModel.updateName(it) })
            Spacer(modifier = Modifier.height(8.dp))
            LabeledTextField(label = "Bio", value = uiState.bio, onValueChange = { viewModel.updateBio(it) })
            Spacer(modifier = Modifier.height(8.dp))
            LabeledTextField(label = "email", value = uiState.email, onValueChange = { viewModel.updateEmail(it) })
            Spacer(modifier = Modifier.height(8.dp))
            LabeledTextField(label = "Phone", value = uiState.phone, onValueChange = { viewModel.updatePhone(it) })
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.toggleEditMode() },
                colors = ButtonDefaults.buttonColors(containerColor = SoftGreen)
            ) {
                Text("Simpan Perubahan", color = Color.Black, fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold)
            }
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                colors = CardDefaults.cardColors(containerColor = if (uiState.isDarkMode) Color.DarkGray else Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(uiState.name, style = MaterialTheme.typography.headlineMedium, fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(uiState.bio, style = MaterialTheme.typography.bodyMedium, fontFamily = FontFamily.SansSerif, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(uiState.email, style = MaterialTheme.typography.bodyMedium, fontFamily = FontFamily.SansSerif)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(uiState.phone, style = MaterialTheme.typography.bodyMedium, fontFamily = FontFamily.SansSerif)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { viewModel.toggleEditMode() },
                colors = ButtonDefaults.buttonColors(containerColor = green)
            ) {
                Text("Edit Profil", color = Color.Black, fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun LabeledTextField(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, fontFamily = FontFamily.SansSerif) },
        modifier = Modifier.fillMaxWidth()
    )
}

