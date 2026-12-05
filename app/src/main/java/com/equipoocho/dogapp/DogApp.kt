package com.equipoocho.dogapp

import android.app.Application
import com.equipoocho.dogapp.data.AppDatabase
import com.equipoocho.dogapp.repository.AppointmentRepository
import com.equipoocho.dogapp.repository.BreedRepository
import com.equipoocho.dogapp.webservice.ApiUtils

/**
 * Application: contenedor de dependencias manual (sin Hilt).
 *
 * Las dependencias se crean con `by lazy`: se construyen la primera vez que se piden y después se
 * reutiliza la misma instancia durante toda la vida de la app.
 *
 * Los ViewModel los obtienen con getApplication<DogApp>().
 */
class DogApp : Application() {

    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }

    val appointmentRepository: AppointmentRepository by lazy {
        AppointmentRepository(database.appointmentDao())
    }

    val breedRepository: BreedRepository by lazy {
        BreedRepository(ApiUtils.getApiService())
    }
}
