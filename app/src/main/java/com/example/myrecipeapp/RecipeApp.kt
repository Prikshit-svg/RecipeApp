package com.example.myrecipeapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun RecipeApp(navController: NavHostController){
    val recipeViewModel:MainViewModel= viewModel()
    val viewstate by recipeViewModel.categoryState
    NavHost(
        navController =navController ,
        startDestination = Screen.RecipeScreen.route

    ){
        composable(Screen.RecipeScreen.route){
            RecipeScreen(viewState=viewstate, navigateToDetail ={categoryKey->
                navController.currentBackStackEntry?.savedStateHandle?.set("key",categoryKey)//here
                //what we are doing is saving the currentbackstack entry of the recipe screen that is
                // the data of FirstScreen(i.e selected Category) and then storing it in into the savedStateHandle(it is like a
                //  container that store states of the screen) and then we are passing the key(i.e "key")
                // with a value of categoryKey
                navController.navigate(Screen.DetailScreen.route)
            } )
        }
        composable(Screen.DetailScreen.route){
            val category=navController.previousBackStackEntry?.savedStateHandle?.get<Category>("key")
                ?:Category("","","","")
            //here we are taking out the savedstatehandle from the previous backstack entry
        // (i.e contents of Recipe Screen)because current backstack entry is the
        // contents of detail screen and then get the value of "key",if the value is null then
            // set an empty Category and store it into the val category

            CategoryDetailScreen(category)
        }

    }
}
