package cl.duoc.hectaria.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.hectaria.model.AppDatabase
import kotlinx.coroutines.launch

// guarda el tipo de usuario con sesion activa para saber que items mostrar en la barra
class NavegacionViewModel(application: Application) : AndroidViewModel(application) {

    var tipo by mutableStateOf("")

    fun refrescar() {
        viewModelScope.launch {
            tipo = AppDatabase.obtener(getApplication()).usuarioDao().sesion()?.tipo ?: ""
        }
    }
}
