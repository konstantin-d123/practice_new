package ci.nsu.mobile.main.ui.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

@Composable
fun MainScreen(viewModel: MainViewModel, onLogout: () -> Unit){
    val uiState by viewModel.uiState.collectAsState()
    //
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Пользователи") },
                actions = {
                    Button(
                        onClick = {
                            viewModel.logout(viewModel.authRepository)
                            onLogout()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) {
                        Text("Выйти")
                    }
                }
            )
        }
    ) {
        paddingValues ->
        Column(modifier = Modifier.fillMaxWidth()) {
            LazyColumn{
                items(uiState.users){
                    user -> UserCard(user = user)
                }
            }
        }
    }
}



@Composable
fun UserCard(user: ci.nsu.mobile.main.data.model.UserDto){
    Card() {
        Column() {
            Text(text=user.login)
            Text(text=user.email)
            Text(text=user.phoneNumber)
            //Text(text=user.person.firstName)
        }
    }
}