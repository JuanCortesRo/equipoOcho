package com.equipoocho.dogapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.equipoocho.dogapp.model.Appointment
import com.equipoocho.dogapp.repository.AppointmentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel del Home: expone las citas guardadas en Firestore.
 *
 * [appointments] viene del Flow del repositorio convertido a LiveData: el repositorio vuelve a emitir
 * cada vez que la colección cambia, así que la lista se actualiza sola al crear, editar o eliminar una cita, sin
 * recargarla a mano. La consulta corre en segundo plano y solo mientras haya un observador activo.
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: AppointmentRepository
) : ViewModel() {

    val appointments: LiveData<List<Appointment>> = repository.getAppointments().asLiveData()
}
