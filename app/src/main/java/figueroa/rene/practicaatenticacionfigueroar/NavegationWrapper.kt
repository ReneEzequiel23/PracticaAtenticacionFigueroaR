package figueroa.rene.practicaatenticacionfigueroar

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import figueroa.rene.practicaatenticacionfigueroar.presentation.initial.InitialScreen
import figueroa.rene.practicaatenticacionfigueroar.presentation.login.LoginScreen
import figueroa.rene.practicaatenticacionfigueroar.presentation.signup.SignupScreen

@Composable
fun NavigationWrapper(navHostController: NavHostController, auth: FirebaseAuth) {

    NavHost(navController = navHostController, startDestination = "Initial") {

        composable("initial") {
            InitialScreen(
                navigateToLogin = { navHostController.navigate("logIn") },
                navigateToSignUp = { navHostController.navigate("signUp") })
        }
        composable("logIn") {
            LoginScreen(auth)
        }
        composable("signUp") {
            SignupScreen(auth)
        }
    }
}