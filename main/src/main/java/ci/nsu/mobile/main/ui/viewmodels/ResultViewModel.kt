package ci.nsu.mobile.main.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ci.nsu.mobile.main.data.local.DepositCalculation
import ci.nsu.mobile.main.data.repository.DepositRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ResultViewModel(
    private val repository: DepositRepository
) : ViewModel() {

    private val _calculation = MutableStateFlow<DepositCalculation?>(null)
    val calculation: StateFlow<DepositCalculation?> = _calculation

    private val _isSaved = MutableStateFlow(false)
    val isSaved: StateFlow<Boolean> = _isSaved

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun setCalculation(
        initialAmount: Double,
        periodMonths: Int,
        interestRate: Double,
        monthlyTopUp: Double?,
        userId: Long
    ) {
        val monthlyRate = interestRate / 100 / 12
        var currentAmount = initialAmount
        var totalInterest = 0.0

        for (i in 1..periodMonths) {
            val interest = currentAmount * monthlyRate
            currentAmount += interest
            totalInterest += interest
            monthlyTopUp?.let { currentAmount += it }
        }

        _calculation.value = DepositCalculation(
            userId = userId,
            initialAmount = initialAmount,
            periodMonths = periodMonths,
            interestRate = interestRate,
            monthlyTopUp = monthlyTopUp,
            finalAmount = currentAmount,
            interestEarned = totalInterest
        )
    }

    fun saveCalculation() {
        viewModelScope.launch {
            _calculation.value?.let { calculation ->
                repository.saveCalculation(calculation)
                _isSaved.value = true
            }
        }
    }
}