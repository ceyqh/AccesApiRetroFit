package campalans.m8.retrofitjc

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import campalans.m8.retrofitjc.ui.theme.Typography

@Composable
fun DispositiuItem(dispositiu: Dispositiu) {
    Row (
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(end = 16.dp, top = 8.dp, bottom = 8.dp)
    ){
        Icon(
            imageVector = Icons.Default.Phone,
            contentDescription = null,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
        )
        Column(modifier = Modifier.weight(1f)){
            Text(text = dispositiu.name, style = Typography.headlineMedium)
            Text(text = "ID: ${dispositiu.id} | Cat: ${dispositiu.categoria ?: dispositiu.idCategoria} | Estat: ${dispositiu.estat}")
            HorizontalDivider()
        }
    }
}