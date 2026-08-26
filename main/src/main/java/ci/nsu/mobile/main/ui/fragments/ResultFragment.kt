package ci.nsu.mobile.main.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import ci.nsu.mobile.main.data.local.AppDatabase
import ci.nsu.mobile.main.data.repository.DepositRepository
import ci.nsu.mobile.main.databinding.FragmentResultBinding
import ci.nsu.mobile.main.ui.viewmodels.ResultViewModel

class ResultFragment : Fragment() {

    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!

    private val args: ResultFragmentArgs by navArgs()

    private lateinit var viewModel: ResultViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = AppDatabase.getInstance(requireContext())
        val repository = DepositRepository(database)
        viewModel = ViewModelProvider(
            this,
            ResultViewModelFactory(repository)
        ).get(ResultViewModel::class.java)

        setupObservers()
        setupListeners()

        viewModel.setCalculation(
            initialAmount = args.initialAmount,
            periodMonths = args.periodMonths,
            interestRate = args.interestRate,
            monthlyTopUp = args.monthlyTopUp
        )
    }

    private fun setupObservers() {
        viewModel.calculation.observe(viewLifecycleOwner) { calculation ->
            if (calculation != null) {
                binding.tvInitialAmount.text = "Стартовый взнос: ${String.format("%.2f", calculation.initialAmount)} руб"
                binding.tvPeriod.text = "Срок: ${calculation.periodMonths} месяцев"
                binding.tvRate.text = "Процентная ставка: ${String.format("%.1f", calculation.interestRate)}%"
                binding.tvMonthlyTopUp.text = if (calculation.monthlyTopUp != null) {
                    "Ежемесячное пополнение: ${String.format("%.2f", calculation.monthlyTopUp)} руб"
                } else {
                    "Ежемесячное пополнение: не указано"
                }
                binding.tvFinalAmount.text = "Итоговая сумма: ${String.format("%.2f", calculation.finalAmount)} руб"
                binding.tvInterestEarned.text = "Начисленные проценты: ${String.format("%.2f", calculation.interestEarned)} руб"
            }
        }

        viewModel.isSaved.observe(viewLifecycleOwner) { isSaved ->
            if (isSaved) {
                Toast.makeText(requireContext(), "Расчёт сохранён!", Toast.LENGTH_SHORT).show()
                binding.btnSave.isEnabled = false
            }
        }
    }

    private fun setupListeners() {
        binding.btnSave.setOnClickListener {
            viewModel.saveCalculation()
        }

        binding.btnGoToMain.setOnClickListener {
            findNavController().popBackStack(R.id.mainFragment, false)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}