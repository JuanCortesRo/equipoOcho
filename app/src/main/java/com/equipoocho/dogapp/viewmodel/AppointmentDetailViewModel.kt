package com.equipoocho.dogapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.equipoocho.dogapp.model.Appointment
import com.equipoocho.dogapp.repository.AppointmentRepository
import com.equipoocho.dogapp.view.fragment.AppointmentDetailFragmentArgs
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

/**
 * ViewModel del Detalle de una cita.
 *
 * El appointmentId llega como argumento de navegación (Safe Args) y se lee del SavedStateHandle,
 * que conserva los argumentos del Fragment aunque la pantalla se recree.
 */
@HiltViewModel
class AppointmentDetailViewModel @Inject constructor(
    private val appointmentRepository: AppointmentRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val appointmentId = AppointmentDetailFragmentArgs.fromSavedStateHandle(savedStateHandle).appointmentId

    val appointment: LiveData<Appointment?> = liveData {
        emit(appointmentRepository.getAppointment(appointmentId))
    }

    private val _navigateHomeEvent = MutableLiveData(false)
    val navigateHomeEvent: LiveData<Boolean> = _navigateHomeEvent

    fun deleteAppointment() {
        viewModelScope.launch {
            appointment.value?.let { appointmentRepository.deleteAppointment(it) }
            _navigateHomeEvent.value = true
        }
    }

    fun consumeNavigateHomeEvent() {
        _navigateHomeEvent.value = false
    }
}
