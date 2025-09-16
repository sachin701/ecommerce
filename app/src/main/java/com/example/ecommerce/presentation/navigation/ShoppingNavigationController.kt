package com.example.ecommerce.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.ecommerce.model.product.Product
import com.google.gson.Gson
import java.net.URLEncoder


object MainDestinations{

    const val PRODUCT_ROUTE = "product"
    const val CART_ROUTE = "cart"
}

@Composable
fun remberShoppingAppNavController(
    navController: NavHostController = rememberNavController()
):ShoppingNavigationController = remember(navController){
    ShoppingNavigationController(navController)
}


class ShoppingNavigationController(
    val navController: NavHostController
) {
    private val currentRoute: String?
        get()= navController.currentDestination?.route
    fun upPress(){
        navController.navigateUp()
    }

    fun navigationToProduct(product : Product, from : NavBackStackEntry){

        if (shouldNavigate(from)){
         val encodedValue =
             URLEncoder.encode(
                 Gson().toJson(product)
             )
        }

    }

    private fun shouldNavigate(from:NavBackStackEntry): Boolean = from.lifecycleIsResumed()

    private fun NavBackStackEntry.lifecycleIsResumed() =
        this.lifecycle.currentState == Lifecycle.State.RESUMED

    private val NavGraph.startDestination : NavDestination?
        get() = findNode(startDestinationId)
    private tailrec fun findStartDestination(graph : NavDestination): NavDestination{
        return if (graph is NavGraph) findStartDestination(graph.startDestination!!) else graph
    }

}