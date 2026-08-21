package ci.nsu.mobile.main.ui.auth.login

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(viewModel: LoginViewModel){

    val uiState by viewModel.uiState.collectAsState()
    if(uiState.isSuccess){

    }


    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
    ) {
        Text(text="Вход", fontSize = 32.sp)

        OutlinedTextField(
            value = uiState.login,
            onValueChange = {viewModel.updateLogin(it)},
            label = {Text("Login")}
        )
        OutlinedTextField(
            value = uiState.password,
            onValueChange = {viewModel.updatePassword(it)},
            label = {Text("Password")}
        )
        if(uiState.errorMessage != null){
            Text(text = uiState.errorMessage.toString())
        }
        Button(onClick = {viewModel.login()}) {
            Text("Войти")
        }

        //TextButton(onClick =) {
        //    Text("Не аккаунта, Зарегистрироваться")
        //}



    }
}