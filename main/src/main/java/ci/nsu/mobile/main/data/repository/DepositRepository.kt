package ci.nsu.mobile.main.data.repository

import ci.nsu.mobile.main.data.local.DepositCalculation
import ci.nsu.mobile.main.data.local.AppDatabase
import kotlinx.coroutines.flow.Flow

class DepositRepository(private val database: AppDatabase) {

    fun getAllCalculations(): Flow<List<DepositCalculation>> {
        return database.depositDao().getAllCalculations()
    }

    suspend fun saveCalculation(calculation: DepositCalculation) {
        database.depositDao().insertCalculation(calculation)
    }

    suspend fun getCalculationById(id: Long): DepositCalculation? {
        return database.depositDao().getCalculationById(id)
    }
}