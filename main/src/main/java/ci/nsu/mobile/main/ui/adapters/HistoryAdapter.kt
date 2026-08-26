package ci.nsu.mobile.main.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ci.nsu.mobile.main.data.local.DepositCalculation
import ci.nsu.mobile.main.databinding.ItemHistoryBinding
import java.text.SimpleDateFormat
import java.util.*

class HistoryAdapter(
    private val onItemClick: (DepositCalculation) -> Unit
) : RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    private var calculations = listOf<DepositCalculation>()

    fun submitList(list: List<DepositCalculation>) {
        calculations = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemHistoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.bind(calculations[position])
    }

    override fun getItemCount() = calculations.size

    inner class HistoryViewHolder(
        private val binding: ItemHistoryBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(calculation: DepositCalculation) {
            val dateFormat = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
            binding.tvDate.text = "Дата: ${dateFormat.format(Date(calculation.calculationDate))}"
            binding.tvInitialAmount.text = "Стартовый взнос: ${String.format("%.2f", calculation.initialAmount)} руб"
            binding.tvFinalAmount.text = "Итоговая сумма: ${String.format("%.2f", calculation.finalAmount)} руб"

            binding.root.setOnClickListener {
                onItemClick(calculation)
            }
        }
    }
}