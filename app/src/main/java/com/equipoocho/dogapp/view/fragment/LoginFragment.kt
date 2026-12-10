package com.equipoocho.dogapp.view.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.equipoocho.dogapp.databinding.FragmentLoginBinding
import com.equipoocho.dogapp.utils.BiometricHelper
import com.equipoocho.dogapp.viewmodel.LoginViewModel
import dagger.hilt.android.AndroidEntryPoint

/**
 * Login con huella. Muestra la imagen del perro, el título y la animación de huella; al tocar la
 * huella se abre el BiometricPrompt (ver [BiometricHelper]) y, si la autenticación es correcta,
 * navega al Home con action_login_to_home (que saca el Login del historial).
 */
@AndroidEntryPoint
class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    private val loginViewModel: LoginViewModel by viewModels()

    // Se crea en onViewCreated (no al tocar la huella): BiometricPrompt debe registrarse antes de
    // mostrarse para recibir bien el resultado, también tras una rotación de pantalla.
    private lateinit var biometricHelper: BiometricHelper

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        binding.lifecycleOwner = viewLifecycleOwner
        binding.viewModel = loginViewModel
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        biometricHelper = BiometricHelper(
            fragment = this,
            onSuccess = {
                loginViewModel.onAuthenticationFinished()
                findNavController().navigate(LoginFragmentDirections.actionLoginToHome())
            },
            onError = { loginViewModel.onAuthenticationFinished() }
        )
        controladores()
    }

    private fun controladores() {
        binding.lottieFingerprint.setOnClickListener {
            loginViewModel.onAuthenticationStarted()
            biometricHelper.showPrompt()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
