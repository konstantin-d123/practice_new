package ci.nsu.mobile.main.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import ci.nsu.mobile.main.databinding.FragmentDepositStep1Binding
import ci.nsu.mobile.main.ui.viewmodels.DepositStep1ViewModel

class DepositStep1Fragment : Fragment() {

    private var _binding: FragmentDepositStep1Binding? = null
    private val binding get() = _binding!!

    private val viewModel: DepositStep1ViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDepositStep1Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupObservers()
        setupListeners()
    }

    private fun setupObservers() {
        viewModel.initialAmount.observe(viewLifecycleOwner) { value ->
            binding.etInitialAmount.setText(value)
        }

        viewModel.periodMonths.observe(viewLifecycleOwner) { value ->
            binding.etPeriodMonths.setText(value)
        }

        viewModel.isValid.observe(viewLifecycleOwner) { isValid ->
            binding.btnNext.isEnabled = isValid
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { message ->
            binding.tvError.text = message
            binding.tvError.visibility = if (message != null) View.VISIBLE else View.GONE
        }
    }

    private fun setupListeners() {
        binding.etInitialAmount.setOnTextChangedListener { text, _, _, _ ->
            viewModel.updateInitialAmount(text.toString())
        }

        binding.etPeriodMonths.setOnTextChangedListener { text, _, _, _ ->
            viewModel.updatePeriodMonths(text.toString())
        }

        binding.btnBackToMain.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnNext.setOnClickListener {
            val initial = binding.etInitialAmount.text.toString().toDoubleOrNull()
            val period = binding.etPeriodMonths.text.toString().toIntOrNull()

            if (initial != null && period != null) {
                val directions = DepositStep1FragmentDirections
                    .actionDepositStep1FragmentToDepositStep2Fragment(
                        initialAmount = initial,
                        periodMonths = period
                    )
                findNavController().navigate(directions)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}