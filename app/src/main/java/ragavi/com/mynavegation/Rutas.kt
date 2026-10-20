package ragavi.com.mynavegation

import kotlinx.serialization.Serializable

// Pantalla sin argumentos
@Serializable
object HomeScreen

// Pantalla con argumentos tipados
@Serializable
data class ProfileScreen(
    val userId: String,
    val userName: String
)