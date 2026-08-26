package ci.nsu.mobile.main.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import ci.nsu.mobile.main.data.local.AppDatabase
import ci.nsu.mobile.main.data.local.DepositCalculation
import ci.nsu.mobile.main.data.repository.DepositRepository
import ci.nsu.mobile.main.databinding.FragmentHistoryBinding
import ci.nsu.mobile.main.ui.adapters.HistoryAdapter
import ci.nsu.mobile.main.ui.viewmodels.HistoryViewModel

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: HistoryViewModel
    private lateinit var adapter: HistoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = AppDatabase.getInstance(requireContext())
        val repository = DepositRepository(database)
        viewModel = ViewModelProvider(
            this,
            HistoryViewModelFactory(repository)
        ).get(HistoryViewModel::class.java)

        setupRecyclerView()
        setupObservers()
        setupListeners()
    }

    private fun setupRecyclerView() {
        adapter = HistoryAdapter { calculation ->
            showCalculationDetails(calculation)
        }
        binding.rvHistory.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@HistoryFragment.adapter
        }
    }

    private fun setupObservers() {
        viewModel.calculations.observe(viewLifecycleOwner) { calculations ->
            adapter.submitList(calculations)
        }
    }

    private fun setupListeners() {
        binding.btnBackToMain.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun showCalculationDetails(calculation: DepositCalculation) {
        val message = """
            Стартовый взнос: ${String.format("%.2f", calculation.initialAmount)} руб
            Срок: ${calculation.periodMonths} месяцев
            Ставка: ${String.format("%.1f", calculation.interestRate)}%
            ${if (calculation.monthlyTopUp != null) "Пополнение: ${String.format("%.2f", calculation.monthlyTopUp)} руб\n" else "Пополнение: не указано\n"}
            Итоговая сумма: ${String.format("%.2f", calculation.finalAmount)} руб
            Начисленные проценты: ${String.format("%.2f", calculation.interestEarned)} руб
        """.trimIndent()

        AlertDialog.Builder(requireContext())
            .setTitle("Детали расчёта")
            .setMessage(message)
            .setPositiveButton("Закрыть", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}