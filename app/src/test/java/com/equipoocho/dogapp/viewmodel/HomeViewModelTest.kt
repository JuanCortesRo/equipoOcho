package com.equipoocho.dogapp.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.equipoocho.dogapp.model.Appointment
import com.equipoocho.dogapp.repository.AppointmentRepository
import com.equipoocho.dogapp.utils.MainDispatcherRule
import kotlinx.coroutines.flow.flowOf
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

/**
 * Pruebas de [HomeViewModel]. El repositorio es un mock de Mockito: el test no toca Firestore.
 *
 * Reglas:
 * - InstantTaskExecutorRule: LiveData actualiza su valor en el mismo hilo del test.
 * - MainDispatcherRule: reemplaza Dispatchers.Main (lo usan viewModelScope y asLiveData()).
 */
class HomeViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var appointmentRepository: AppointmentRepository

    @Before
    fun setUp() {
        appointmentRepository = mock(AppointmentRepository::class.java)
    }

    @Test
    fun `appointments expone la lista que entrega el repositorio`() {
        // Given
        val appointments = listOf(
            Appointment(id = "a1", turn = 1, petName = "Cory", breed = "pug", symptom = "No come"),
            Appointment(id = "a2", turn = 2, petName = "Zeus", breed = "akita", symptom = "Solo duerme")
        )
        `when`(appointmentRepository.getAppointments()).thenReturn(flowOf(appointments))

        // When
        val homeViewModel = HomeViewModel(appointmentRepository)
        homeViewModel.appointments.observeForever { }

        // Then
        assertEquals(appointments, homeViewModel.appointments.value)
    }
}
