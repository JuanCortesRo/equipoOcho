package com.equipoocho.dogapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Cita de una mascota, guardada en la tabla "appointments" de Room.
 *
 * [id] lo autogenera Room y es el turno que se muestra como "#n".
 * [imageUrl] es la URL de dog.ceo para la raza, obtenida al crear o editar la cita.
 */
@Entity(tableName = "appointments")
data class Appointment(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val petName: String,   // máximo 15 caracteres
    val breed: String,
    val ownerName: String, // máximo 30 caracteres
    val phone: String,     // solo números, máximo 10
    val symptom: String,
    val imageUrl: String? = null
)
