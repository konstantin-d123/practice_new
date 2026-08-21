package ci.nsu.mobile.main.data.repository

import ci.nsu.mobile.main.data.model.AuthResponse
import ci.nsu.mobile.main.data.model.GroupDto
import ci.nsu.mobile.main.data.model.RegisterRequest
import ci.nsu.mobile.main.data.model.UserDto
import ci.nsu.mobile.main.data.network.RetrofitClient
import ci.nsu.mobile.main.data.storage.TokenManager
import okio.IOException

class AuthRepository (private val retrofitClient: RetrofitClient, private  val tokenManager: TokenManager) {
    fun login(login: String, password: String): Result<AuthResponse>{
        return try {
            val response = retrofitClient.apiService.login(mapOf("login" to login, "password" to password))
            tokenManager.token = response.token
            tokenManager.userLogin = login
            Result.success(response)
        }catch (e: Exception){
            Result.failure(Exception("Login failed: ${e.message}"))
        }catch (e: IOException){
            Result.failure(Exception("Network failed: ${e.message}"))
        }
    }

    fun register(request: RegisterRequest): Result<Unit>{
        return try {
            retrofitClient.apiService.register(request)
            Result.success(Unit)
        }catch (e: Exception){
            Result.failure(Exception("Register failed: ${e.message}"))
        }catch (e: IOException){
            Result.failure(Exception("Network failed: ${e.message}"))
        }
    }

    fun getUsers(): Result<List<UserDto>>{
        return try {
            val users = retrofitClient.apiService.getUsers()
            Result.success(users)
        }
        catch (e: Exception){
            Result.failure(Exception("Failed to load users failed: ${e.message}"))
        }catch (e: IOException){
            Result.failure(Exception("Network failed: ${e.message}"))
        }
    }


    fun getGroups(): Result<List<GroupDto>>{
        return try {
            val groups = retrofitClient.apiService.getGroups()
            Result.success(groups)
        }
        catch (e: Exception){
            Result.failure(Exception("Failed to load groups failed: ${e.message}"))
        }catch (e: IOException){
            Result.failure(Exception("Network failed: ${e.message}"))
        }
    }


    fun logout(){
        tokenManager.clear()
    }

    fun isLoggedIn(): Boolean = tokenManager.isLoggedIn()
}