package campalans.m8.retrofitjc

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import campalans.m8.retrofitjc.ui.theme.Typography

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    dispositius: List<Dispositiu>,
    onCreateClick: () -> Unit = {},
    onDeleteClick: (Long) -> Unit = {},
    onGetOneClick: (Long) -> Unit = {},
    onGetAllClick: () -> Unit = {}
) {
    Column(modifier.padding(16.dp)) {
        Text(
            text = "Panell de Proves API",
            modifier = Modifier.fillMaxWidth(),
            style = Typography.displayMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onGetAllClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("1. Mostrar Tots els Dispositius")
        }

        Button(
            onClick = { onGetOneClick(1L) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("2. Mostrar Dispositiu ID: 1 (Logcat)")
        }

        Button(
            onClick = onCreateClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("3. Afegir Dispositiu (Dades Fixes)")
        }

        Button(
            onClick = { onDeleteClick(1L) },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
        ) {
            Text("4. Esborrar Dispositiu ID: 1", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Resultat de la llista:", style = Typography.bodyLarge)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(dispositius.size) { index ->
                DispositiuItem(dispositiu = dispositius[index])
            }
        }
    }
}