package ci.nsu.mobile.main.data.network

import ci.nsu.mobile.main.data.storage.TokenManager
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class RetrofitClient(private val tokenManager: TokenManager) {
    var baseUrl: String = "http://192.168.200.160:8080/api/"

    private val client by lazy {
        OkHttpClient.Builder()
            .addInterceptor (AuthInterceptor(tokenManager))
            .connectTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    private  val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val apiService: ApiService by lazy{
        retrofit.create(ApiService::class.java)
    }

}