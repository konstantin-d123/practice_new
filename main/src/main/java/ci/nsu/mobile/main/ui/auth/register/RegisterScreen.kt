package ci.nsu.mobile.main.ui.auth.register

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import ci.nsu.mobile.main.ui.auth.login.RegisterViewModel

@Composable
fun RegisterScreen(viewModel: RegisterViewModel){
    val uiState by viewModel.uiState.collectAsState()
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
        Text(text="Регистрация", fontSize = 32.sp)

        OutlinedTextField(
            value = uiState.firstName,
            onValueChange = {viewModel.updateField("firstName", it)},
            label = {Text("Имя")}
        )
        OutlinedTextField(
            value = uiState.lastName,
            onValueChange = {viewModel.updateField("lastName", it)},
            label = {Text("lastName")}
        )
        OutlinedTextField(
            value = uiState.middleName,
            onValueChange = {viewModel.updateField("middleName", it)},
            label = {Text("middleName")}
        )
        OutlinedTextField(
            value = uiState.birthDate,
            onValueChange = {viewModel.updateField("birthDate", it)},
            label = {Text("birthDate")}
        )
        OutlinedTextField(
            value = uiState.gender,
            onValueChange = {viewModel.updateField("gender", it)},
            label = {Text("gender")}
        )
       if(uiState.groups.isNotEmpty()){
           DropdownMenu(expanded = false, onDismissRequest = {}, modifier = Modifier.fillMaxWidth()) {
              uiState.groups.forEach { group ->
                  DropdownMenuItem(text = {Text(group.name)}, onClick = viewModel.selectGroup(group.id))
              }
           }
       }

        OutlinedTextField(
            value = uiState.login,
            onValueChange = {viewModel.updateField("login", it)},
            label = {Text("login")}
        )


        OutlinedTextField(
            value = uiState.password,
            onValueChange = {viewModel.updateField("password", it)},
            label = {Text("password")}
        )


        OutlinedTextField(
            value = uiState.email,
            onValueChange = {viewModel.updateField("email", it)},
            label = {Text("email")}
        )


        OutlinedTextField(
            value = uiState.phoneNumber,
            onValueChange = {viewModel.updateField("phoneNumber", it)},
            label = {Text("phoneNumber")}
        )
        //RegisterField(uiState.phoneNumber, viewModel.updateField("phoneNumber", it), "phoneNumber", false)

        if(uiState.errorMessage != null){
            Text(text = uiState.errorMessage ?: "",color = MaterialTheme.colorScheme.error)
        }

        Button(onClick = {viewModel.register()}, modifier = Modifier.fillMaxWidth()) {
            Text("Зарегистрироваться")
        }
    }
}


@Composable
fun RegisterField(value: String, OnValueChange: (String) -> Unit, label: String, isPassword: Boolean = false){
    OutlinedTextField(
        value = value,
        onValueChange = OnValueChange,
        label = {Text(label)}
    )
}