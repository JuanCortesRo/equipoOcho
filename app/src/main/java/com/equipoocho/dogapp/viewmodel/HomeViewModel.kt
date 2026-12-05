package com.equipoocho.dogapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import com.equipoocho.dogapp.DogApp
import com.equipoocho.dogapp.model.Appointment

/**
 * ViewModel del Home: expone las citas guardadas en Room.
 *
 * [appointments] viene del Flow del repositorio convertido a LiveData: Room vuelve a emitir cada vez
 * que la tabla cambia, así que la lista se actualiza sola al crear, editar o eliminar una cita, sin
 * recargarla a mano. La consulta corre en segundo plano y solo mientras haya un observador activo.
 */
class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = getApplication<DogApp>().appointmentRepository

    val appointments: LiveData<List<Appointment>> = repository.getAppointments().asLiveData()
}
