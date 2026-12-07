package com.equipoocho.dogapp.view.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.equipoocho.dogapp.databinding.FragmentSplashBinding
import dagger.hilt.android.AndroidEntryPoint

/**
 * Splash: primera pantalla de la app. Pasa al Login con action_splash_to_login, que saca el Splash
 * del historial para que el botón atrás del Login cierre la app.
 */
@AndroidEntryPoint
class SplashFragment : Fragment() {

    private var _binding: FragmentSplashBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSplashBinding.inflate(inflater, container, false)
        binding.lifecycleOwner = viewLifecycleOwner
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // TODO: diseño del splash y esperar 5 segundos antes de navegar.
        findNavController().navigate(SplashFragmentDirections.actionSplashToLogin())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
