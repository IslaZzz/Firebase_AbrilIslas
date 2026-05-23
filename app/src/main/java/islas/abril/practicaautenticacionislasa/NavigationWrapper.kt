package islas.abril.practicaautenticacionislasa

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import islas.abril.practicaautenticacionislasa.screens.HomeScreen
import islas.abril.practicaautenticacionislasa.screens.InitialScreen
import islas.abril.practicaautenticacionislasa.screens.LoginScreen
import islas.abril.practicaautenticacionislasa.screens.SignUpScreen


@Composable
    fun NavigationWrapper(navHostController: NavHostController, auth: FirebaseAuth) {

        NavHost(navController = navHostController, startDestination = "home") {
            composable("initial") {
                InitialScreen(navigateToLogin = { navHostController.navigate("logIn") },
                    navigateToSignUp = { navHostController.navigate("signUp") })
            }
            composable("logIn") {
                LoginScreen(auth){ navHostController.navigate("home") }
            }
            composable("signUp") {
                SignUpScreen(auth)
            }
            composable("home"){
                HomeScreen()
            }
        }
    }