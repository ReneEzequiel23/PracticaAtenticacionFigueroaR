package figueroa.rene.practicaatenticacionfigueroar

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import figueroa.rene.practicaatenticacionfigueroar.presentation.initial.InitialScreen
import figueroa.rene.practicaatenticacionfigueroar.presentation.login.LoginScreen
import figueroa.rene.practicaatenticacionfigueroar.presentation.signup.SignupScreen
import figueroa.rene.practicaautenticacionfigueroarene.presentation.home.HomeScreen

@Composable
fun NavigationWrapper(
    navHostController: NavHostController,
    auth: FirebaseAuth
) {

    NavHost(navController = navHostController, startDestination = "home") {

        composable("initial") {
            InitialScreen(
                navigateToLogin = { navHostController.navigate("logIn") },
                navigateToSignUp = { navHostController.navigate("signUp") })
        }
        composable("logIn") {
            LoginScreen(auth){ navHostController.navigate("home") }
        }
        composable("signUp") {
            SignupScreen(auth)
        }
        composable("home"){
            HomeScreen()
        }
    }
}