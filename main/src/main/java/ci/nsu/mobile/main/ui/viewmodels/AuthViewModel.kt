package ci.nsu.mobile.main.ui.viewmodels

import androidx.lifecycle.ViewModel
import ci.nsu.mobile.main.data.repository.AuthRepository

class AuthViewModel(private val authRepository: AuthRepository): ViewModel() {


    fun logout(){
        authRepository.logout()
    }

    fun checkAuthState(){
        authRepository.chackAuth()
    }
}