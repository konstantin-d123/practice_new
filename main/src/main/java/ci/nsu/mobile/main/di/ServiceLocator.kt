package ci.nsu.mobile.main.di

import android.content.Context
import ci.nsu.mobile.main.data.local.AppDatabase
import ci.nsu.mobile.main.data.network.RetrofitClient
import ci.nsu.mobile.main.data.repository.AuthRepository
import ci.nsu.mobile.main.data.repository.DepositRepository
import ci.nsu.mobile.main.data.storage.TokenManager
import ci.nsu.mobile.main.data.storage.UserPreferences

class ServiceLocator(private val context: Context) {
    private val database: AppDatabase by lazy { AppDatabase.getInstance(context) }

    private val tokenManager: TokenManager by lazy {
        TokenManager(context)
    }

    private val userPreferences: UserPreferences by lazy {
        UserPreferences(context)
    }

    private val retrofitClient: RetrofitClient by lazy {
        RetrofitClient(tokenManager)
    }

    val authRepository: AuthRepository by lazy { AuthRepository(retrofitClient,tokenManager,userPreferences) }
    val depositRepository: DepositRepository by lazy { DepositRepository(DepositRepository(database, userPreferences)) }

}