package campalans.m8.retrofitjc

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import campalans.m8.retrofitjc.ui.theme.RetrofitJCTheme
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {

    private val retrofit = Retrofit.Builder()
        .baseUrl(Constants.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val service = retrofit.create(DispositiuService::class.java)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetrofitJCTheme {
                var dispositius by remember { mutableStateOf(listOf<Dispositiu>()) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding),
                        dispositius = dispositius,
                        onGetAllClick = {
                            refreshDispositius { result -> dispositius = result }
                        },
                        onGetOneClick = { id ->
                            obtenirUnSolDispositiu(1)
                        },
                        onCreateClick = {
                            crearNouDispositiu { refreshDispositius { result -> dispositius = result } }
                        },
                        onDeleteClick = { id ->
                            eliminarDispositiu(id) { refreshDispositius { result -> dispositius = result } }
                        }
                    )
                }
            }
        }
    }

    private fun refreshDispositius(onResult: (List<Dispositiu>) -> Unit) {
        lifecycleScope.launch {
            try {
                val llista = service.getAllDispositius()
                onResult(llista)
                Log.d("API_TEST", "getAll completat correctament.")
            } catch (e: Exception) {
                Log.e("API_TEST", "Error getAll: ${e.message}")
            }
        }
    }

    private fun obtenirUnSolDispositiu(id: Long) {
        lifecycleScope.launch {
            try {
                val disp = service.getDispositiuById(id)
                Log.d("API_TEST", "GET id $id -> Name: ${disp.name}, Categoria: ${disp.idCategoria}, Disponible: ${disp.estat}")
            } catch (e: Exception) {
                Log.e("API_TEST", "Error getById per l'id $id: ${e.message}")
            }
        }
    }

    private fun crearNouDispositiu(onSuccess: () -> Unit) {
        lifecycleScope.launch {
            try {
                val defecte = Dispositiu(
                    id = null,
                    name = "Dispositiu Prova M8",
                    idCategoria = 1,
                    categoria = "Portàtils",
                    estat = "Disponible"
                )
                service.createDispositiu(defecte)
                Log.d("API_TEST", "POST realitzat correctament amb dades fixes")
                onSuccess()
            } catch (e: Exception) {
                Log.e("API_TEST", "Error post: ${e.message}")
            }
        }
    }

    private fun eliminarDispositiu(id: Long, onSuccess: () -> Unit) {
        lifecycleScope.launch {
            try {
                val response = service.deleteDispositiu(id)
                if (response.isSuccessful) {
                    Log.d("API_TEST", "DELETE realitzat per l'ID: $id")
                    onSuccess()
                } else {
                    Log.e("API_TEST", "DELETE denegat pel servidor. Codi: ${response.code()}")
                }
            } catch (e: Exception) {
                Log.e("API_TEST", "Error delete per l'id $id: ${e.message}")
            }
        }
    }
}