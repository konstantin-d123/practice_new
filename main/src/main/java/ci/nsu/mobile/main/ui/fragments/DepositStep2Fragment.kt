package ci.nsu.mobile.main.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import ci.nsu.mobile.main.databinding.FragmentDepositStep2Binding
import ci.nsu.mobile.main.ui.viewmodels.DepositStep2ViewModel

class DepositStep2Fragment : Fragment() {

    private var _binding: FragmentDepositStep2Binding? = null
    private val binding get() = _binding!!

    private val viewModel: DepositStep2ViewModel by viewModels()
    private val args: DepositStep2FragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDepositStep2Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupObservers()
        setupListeners()

        viewModel.updatePeriodMonths(args.periodMonths)
    }

    private fun setupObservers() {
        viewModel.availableRates.observe(viewLifecycleOwner) { rates ->
            if (rates.isEmpty()) {
                binding.tvRateInfo.text = viewModel.errorMessage.value ?: "Нет доступных ставок"
                binding.actvRate.setText("")
                binding.btnCalculate.isEnabled = false
            } else {
                val adapter = ArrayAdapter(
                    requireContext(),
                    android.R.layout.simple_dropdown_item_1line,
                    rates.map { "$it%" }
                )
                binding.actvRate.setAdapter(adapter)

                viewModel.selectedRate.value?.let { rate ->
                    val index = rates.indexOf(rate)
                    if (index >= 0) {
                        binding.actvRate.setText("${rates[index]}%", false)
                    }
                }

                binding.tvRateInfo.text = "Доступные ставки: ${rates.joinToString { "$it%" }}"
                binding.btnCalculate.isEnabled = true
            }
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { message ->
            if (message != null && viewModel.availableRates.value?.isEmpty() == true) {
                binding.tvRateInfo.text = message
                binding.btnCalculate.isEnabled = false
            }
        }

        viewModel.monthlyTopUp.observe(viewLifecycleOwner) { value ->
            binding.etMonthlyTopUp.setText(value)
        }
    }

    private fun setupListeners() {
        binding.etMonthlyTopUp.setOnTextChangedListener { text, _, _, _ ->
            viewModel.updateMonthlyTopUp(text.toString())
        }

        binding.actvRate.setOnItemClickListener { _, _, position, _ ->
            val rates = viewModel.availableRates.value ?: emptyList()
            if (position < rates.size) {
                viewModel.selectRate(rates[position])
            }
        }

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnCalculate.setOnClickListener {
            val monthlyTopUpText = binding.etMonthlyTopUp.text.toString()
            val monthlyTopUp = if (monthlyTopUpText.isNotEmpty()) {
                monthlyTopUpText.toDoubleOrNull()
            } else {
                null
            }

            val rate = viewModel.selectedRate.value

            if (rate != null) {
                val directions = DepositStep2FragmentDirections
                    .actionDepositStep2FragmentToResultFragment(
                        initialAmount = args.initialAmount,
                        periodMonths = args.periodMonths,
                        interestRate = rate,
                        monthlyTopUp = monthlyTopUp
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