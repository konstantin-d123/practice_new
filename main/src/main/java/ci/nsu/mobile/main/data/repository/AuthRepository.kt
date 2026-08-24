package ci.nsu.mobile.main.data.repository

import ci.nsu.mobile.main.data.model.AuthResponse
import ci.nsu.mobile.main.data.model.GroupDto
import ci.nsu.mobile.main.data.model.RegisterRequest
import ci.nsu.mobile.main.data.model.UserDto
import ci.nsu.mobile.main.data.network.RetrofitClient
import ci.nsu.mobile.main.data.storage.TokenManager
import java.io.IOException

class AuthRepository(
    private val retrofitClient: RetrofitClient,
    private val tokenManager: TokenManager
) {

    suspend fun login(login: String, password: String): Result<AuthResponse> {
        return try {
            val response = retrofitClient.apiService.login(
                mapOf("login" to login, "password" to password)
            )
            tokenManager.token = response.token
            tokenManager.userLogin = login
            Result.success(response)
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Login failed: ${e.message}"))
        }
    }

    suspend fun register(request: RegisterRequest): Result<Unit> {
        return try {
            retrofitClient.apiService.register(request)
            Result.success(Unit)
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Registration failed: ${e.message}"))
        }
    }

    suspend fun getUsers(): Result<List<UserDto>> {
        return try {
            val users = retrofitClient.apiService.getUsers()
            Result.success(users)
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Failed to load users: ${e.message}"))
        }
    }

    suspend fun getGroups(): Result<List<GroupDto>> {
        return try {
            val groups = retrofitClient.apiService.getGroups()
            Result.success(groups)
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Failed to load groups: ${e.message}"))
        }
    }

    fun logout() {
        tokenManager.clear()
    }

    fun isLoggedIn(): Boolean = tokenManager.isLoggedIn()
}