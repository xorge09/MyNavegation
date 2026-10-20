package ragavi.com.mynavegation
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

NavHost(
navController = navController,
startDestination = HomeScreen
) {
    composable<HomeScreen> {
        HomeScreen(
            onNavigateToProfile = { id, name ->
                navController.navigate(ProfileScreen(userId = id, userName = name))
            }
        )
    }

    composable<ProfileScreen> { backStackEntry ->
        val profileArgs: ProfileScreen = backStackEntry.toRoute()

        ProfileScreen(
            userId = profileArgs.userId,
            userName = profileArgs.userName,
            onBack = { navController.popBackStack() }
        )
    }
}
}