package ci.nsu.mobile.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import ci.nsu.mobile.main.data.network.RetrofitClient
import ci.nsu.mobile.main.data.repository.AuthRepository
import ci.nsu.mobile.main.data.storage.TokenManager
import ci.nsu.mobile.main.ui.auth.login.LoginScreen
import ci.nsu.mobile.main.ui.auth.register.RegisterScreen
import ci.nsu.mobile.main.ui.main.MainScreen
import ci.nsu.mobile.main.ui.theme.MyAppTheme

class MainActivity : ComponentActivity() {

    private lateinit var tokenManager: TokenManager
    private lateinit var retrofitClient: RetrofitClient
    private lateinit var authRepository: AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Инициализация зависимостей
        tokenManager = TokenManager(applicationContext)
        retrofitClient = RetrofitClient(tokenManager)
        authRepository = AuthRepository(retrofitClient, tokenManager)

        setContent {
            MyAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(authRepository = authRepository)
                }
            }
        }
    }
}

@Composable
fun AppNavigation(authRepository: AuthRepository) {
    var isLoggedIn by remember { mutableStateOf(authRepository.isLoggedIn()) }
    var showRegister by remember { mutableStateOf(false) }

    when {
        showRegister -> {
            RegisterScreen(
                onRegisterSuccess = {
                    showRegister = false
                },
                onNavigateToLogin = { showRegister = false }
            )
        }
        isLoggedIn -> {
            MainScreen(
                onLogout = {
                    isLoggedIn = false
                },
                viewModel = viewModel(
                    factory = MainScreenViewModelFactory(authRepository)
                )
            )
        }
        else -> {
            LoginScreen(
                onLoginSuccess = { isLoggedIn = true },
                onNavigateToRegister = { showRegister = true },
                viewModel = viewModel(
                    factory = LoginViewModelFactory(authRepository)
                )
            )
        }
    }
}