package ci.nsu.mobile.main.data.repository

import ci.nsu.mobile.main.data.local.DepositCalculation
import ci.nsu.mobile.main.data.local.AppDatabase
import kotlinx.coroutines.flow.Flow
import ci.nsu.mobile.main.data.storage.UserPreferences

class DepositRepository(private val database: AppDatabase, private val userPreferences: UserPreferences) {

    fun getAllCalculations(): Flow<List<DepositCalculation>> {
        val userId = userPreferences.userId
        return database.depositDao().getAllCalculations(userId)
    }

    suspend fun saveCalculation(calculation: DepositCalculation) {
        database.depositDao().insertCalculation(calculation)
    }

    suspend fun getCalculationById(id: Long): DepositCalculation?
    {
        val userId = userPreferences.userId
        return database.depositDao().getCalculationById(id, userId)
    }


    suspend fun deleteCalculation(id: Long): DepositCalculation?
    {
        val userId = userPreferences.userId
        return database.depositDao().deleteCalculation(id, userId)
    }
}