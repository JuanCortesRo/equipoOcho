package com.equipoocho.dogapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel del Login. Expone [isLoading] para mostrar el indicador reutilizable mientras se
 * espera la autenticación (biometría hoy; el login con Firebase lo usará igual).
 */
@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun onAuthenticationStarted() {
        _isLoading.value = true
    }

    fun onAuthenticationFinished() {
        _isLoading.value = false
    }
}
