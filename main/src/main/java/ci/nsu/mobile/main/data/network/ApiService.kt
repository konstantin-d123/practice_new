package ci.nsu.mobile.main.data.network

import ci.nsu.mobile.main.data.model.AuthResponse
import ci.nsu.mobile.main.data.model.GroupDto
import ci.nsu.mobile.main.data.model.RegisterRequest
import ci.nsu.mobile.main.data.model.UserDto
import retrofit2.http.*

interface ApiService {

    //https://192.168.1/api/auth/login
    @POST("auth/login")
    fun login(@Body b: Map<String, String>): AuthResponse

    @POST("auth/register")
    fun register(@Body b: RegisterRequest): Unit

    @GET("users")
    fun getUsers(): List<UserDto>

    @GET("groups")
    fun getGroups(): List<GroupDto>

}