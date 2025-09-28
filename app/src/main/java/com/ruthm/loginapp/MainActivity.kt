package com.ruthm.loginapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text


sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
}


@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(Screen.Register.route) }
            )

        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onNavigateToLogin = { navController.popBackStack() }
            )
        }
    }
}




@Composable
fun LoginScreen(onNavigateToRegister: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.65f)
                .align(Alignment.BottomCenter),
            shape = RoundedCornerShape(
                topStart = 48.dp,
                topEnd = 0.dp,
                bottomStart = 0.dp,
                bottomEnd = 0.dp
            ),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Login",
                    color = Color.Black,
                    fontSize = 40.sp,
                )

                Spacer(modifier = Modifier.height(16.dp))

                CustomTextField(label = "Email", value = email, onValueChange = { email = it }, placeholder = "vijaybhuva90@gmail.com")

                Spacer(modifier = Modifier.height(8.dp))


                CustomTextField(label = "Password", value = password, onValueChange = { password = it }, isPassword = true, placeholder = "...........")


                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {},
                    modifier = Modifier
                        .height(60.dp)
                        .width(300.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black, 
                        contentColor = Color.White
                    )

                ) {
                    Text("Login")
                }

                Spacer(modifier = Modifier.height(16.dp))

                TextButton(onClick = onNavigateToRegister) {
                    Text("Don’t have any account? Sign Up",
                        color = Color.Black)
                }

            }
        }
        AsyncImage(
            model = "https://cdn.pixabay.com/photo/2015/10/05/22/37/blank-profile-picture-973460_1280.png",
            contentDescription = "Logo",
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.TopCenter)
                .padding(top = 80.dp)
        )
    }
}



@Composable
fun CustomTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    isPassword: Boolean = false
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 8.dp,
        color = Color.White,
        modifier = Modifier
            .width(300.dp) // 👈 ancho fijo, puedes cambiar a fillMaxWidth()
            .padding(8.dp)
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = {
                Text(
                    text = label,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            },
            placeholder = {
                Text(
                    text = placeholder,
                    color = Color.Gray
                )
            },
            singleLine = true,
            textStyle = LocalTextStyle.current.copy(color = Color.Black),
            visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.White,
                unfocusedBorderColor = Color.White,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                cursorColor = Color.Black
            )
        )
    }
}





@Composable
fun RegisterScreen(onNavigateToLogin: () -> Unit) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Scaffold { padding ->
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.85f)
                .align(Alignment.BottomCenter),
            shape = RoundedCornerShape(
                topStart = 48.dp,
                topEnd = 0.dp,
                bottomStart = 0.dp,
                bottomEnd = 0.dp
            ),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(16.dp))

                CustomTextField(
                    label = "First name",
                    value = firstName,
                    onValueChange = { firstName = it },
                    placeholder = "Vijay"
                )

                Spacer(modifier = Modifier.height(8.dp))


                CustomTextField(
                    label = "Last name",
                    value = lastName,
                    onValueChange = { lastName = it },
                    isPassword = true,
                    placeholder = "Bhuva"
                )


                Spacer(modifier = Modifier.height(16.dp))

                CustomTextField(
                    label = "Email",
                    value = email,
                    onValueChange = { email = it },
                    isPassword = true,
                    placeholder = "vijaybhuva90@gmail.com"
                )

                Spacer(modifier = Modifier.height(16.dp))

                CustomTextField(label = "Password", value = password, onValueChange = { password = it }, isPassword = true, placeholder = "...........")


                Spacer(modifier = Modifier.height(16.dp))

                CustomTextField(label = "Confirm password", value = confirmPassword, onValueChange = { confirmPassword = it }, isPassword = true, placeholder = "...........")

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {},
                    modifier = Modifier
                        .height(60.dp)
                        .width(300.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    )

                ) {
                    Text("Sign Up")
                }

                Spacer(modifier = Modifier.height(16.dp))


                TextButton(onClick = onNavigateToLogin) {
                    Text("Don’t have any account? Sign Up",
                        color = Color.Black)
                }


            }



            }
                }
            }
        }

        class MainActivity : ComponentActivity() {
            override fun onCreate(savedInstanceState: Bundle?) {
                super.onCreate(savedInstanceState)
                setContent {
                    AppNavigation()
                }
            }
        }


        @Preview(showBackground = true)
        @Composable
        fun LoginPreview() {
            LoginScreen(onNavigateToRegister = {})


        }

        @Preview(showBackground = true)
        @Composable
        fun RegisterPreview() {
            RegisterScreen(onNavigateToLogin = {})
        }


