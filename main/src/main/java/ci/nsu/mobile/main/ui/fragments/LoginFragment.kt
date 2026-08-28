package ci.nsu.mobile.main.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.viewmodel.ViewModelFactoryDsl
import androidx.navigation.fragment.findNavController
import ci.nsu.mobile.main.databinding.FragmentMainBinding
import ci.nsu.mobile.main.di.ServiceLocator
import ci.nsu.mobile.main.ui.LoginViewModelFactory
import ci.nsu.mobile.main.ui.auth.login.LoginViewModel

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    private val viewMode: LoginViewModel by viewModels{
        ViewModelFactory(ServiceLocator(requireContext()))
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupObs()
        setupListeners()
    }

    private fun setupObs(){
        binding.btnRegister.setOnClickListener{
            if(val)
        }
    }

    private fun setupListeners(){

    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}