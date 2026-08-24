package ci.nsu.mobile.main.ui.auth.register

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: RegisterViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            onRegisterSuccess()
            viewModel.resetSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Регистрация",
            fontSize = 32.sp,
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(top = 32.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Поля ввода
        RegisterField(
            value = uiState.firstName,
            onValueChange = { viewModel.updateField("firstName", it) },
            label = "Имя"
        )

        RegisterField(
            value = uiState.lastName,
            onValueChange = { viewModel.updateField("lastName", it) },
            label = "Фамилия"
        )

        RegisterField(
            value = uiState.middleName,
            onValueChange = { viewModel.updateField("middleName", it) },
            label = "Отчество"
        )

        RegisterField(
            value = uiState.birthDate,
            onValueChange = { viewModel.updateField("birthDate", it) },
            label = "Дата рождения (YYYY-MM-DD)"
        )

        RegisterField(
            value = uiState.gender,
            onValueChange = { viewModel.updateField("gender", it) },
            label = "Пол (MALE/FEMALE)"
        )

        // Выбор группы
        if (uiState.groups.isNotEmpty()) {
            ExposedDropdownMenuBox(
                expanded = false,
                onExpandedChange = {}
            ) {
                OutlinedTextField(
                    value = uiState.groups.find { it.id == uiState.groupId }?.name ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Группа") },
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = false) }
                )
                DropdownMenu(
                    expanded = false,
                    onDismissRequest = {},
                    modifier = Modifier.fillMaxWidth()
                ) {
                    uiState.groups.forEach { group ->
                        DropdownMenuItem(
                            text = { Text(group.name) },
                            onClick = { viewModel.selectGroup(group.id) }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        RegisterField(
            value = uiState.login,
            onValueChange = { viewModel.updateField("login", it) },
            label = "Логин"
        )

        RegisterField(
            value = uiState.password,
            onValueChange = { viewModel.updateField("password", it) },
            label = "Пароль",
            isPassword = true
        )

        RegisterField(
            value = uiState.email,
            onValueChange = { viewModel.updateField("email", it) },
            label = "Email"
        )

        RegisterField(
            value = uiState.phoneNumber,
            onValueChange = { viewModel.updateField("phoneNumber", it) },
            label = "Номер телефона"
        )

        if (uiState.errorMessage != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = uiState.errorMessage ?: "",
                color = MaterialTheme.colorScheme.error,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { viewModel.register() },
            enabled = !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else {
                Text("Зарегистрироваться")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = onNavigateToLogin) {
            Text("Уже есть аккаунт? Войти")
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun RegisterField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isPassword: Boolean = false
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = if (isPassword)
                KeyboardOptions(keyboardType = KeyboardType.Password)
            else KeyboardOptions.Default,
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
    }
}