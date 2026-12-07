package com.equipoocho.dogapp.repository

import com.google.firebase.auth.FirebaseAuth
import javax.inject.Inject

/**
 * Inicio de sesión y registro con Firebase Authentication (correo y contraseña).
 *
 * Errores: ningún método lanza excepciones; devuelven false si Firebase rechaza la operación
 * (credenciales incorrectas, correo ya registrado, contraseña de menos de 6 caracteres o sin red).
 */
class AuthRepository @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) {

    /** @return true si el correo y la contraseña corresponden a un usuario registrado. */
    suspend fun login(email: String, password: String): Boolean {
        TODO("signInWithEmailAndPassword(email, password).await() dentro de try/catch")
    }

    /** @return true si se creó el usuario (Firebase también deja la sesión iniciada). */
    suspend fun register(email: String, password: String): Boolean {
        TODO("createUserWithEmailAndPassword(email, password).await() dentro de try/catch")
    }
}
