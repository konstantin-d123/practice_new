package ci.nsu.mobile.main.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DepositStep2ViewModel : ViewModel() {
    private val _monthlyTopUp = MutableStateFlow("")
    val monthlyTopUp: StateFlow<String> = _monthlyTopUp

    private val _availableRates = MutableStateFlow<List<Double>>(emptyList())
    val availableRates: StateFlow<List<Double>> = _availableRates

    private val _selectedRate = MutableStateFlow<Double?>(null)
    val selectedRate: StateFlow<Double?> = _selectedRate

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun updateMonthlyTopUp(value: String) {
        _monthlyTopUp.value = value
    }

    fun updatePeriodMonths(periodMonths: Int?) {
        val rates = when {
            periodMonths == null -> {
                _errorMessage.value = "Укажите срок вклада"
                emptyList()
            }
            periodMonths < 6 -> {
                _errorMessage.value = null
                listOf(15.0)
            }
            periodMonths < 12 -> {
                _errorMessage.value = null
                listOf(10.0)
            }
            else -> {
                _errorMessage.value = null
                listOf(5.0)
            }
        }
        _availableRates.value = rates
        if (rates.isNotEmpty()) {
            _selectedRate.value = rates.first()
        } else {
            _selectedRate.value = null
        }
    }

    fun selectRate(rate: Double) {
        _selectedRate.value = rate
    }
}