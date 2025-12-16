package com.example.myrecipeapp



sealed class Screen(val route: String)//You should consider using a sealed class (or sealed interface) instead of a regular
// class when you want to represent a restricted or fixed set of types [1, 3]. The key benefit is that
// all direct subclasses of a sealed class are known at compile time, and no other subclasses
// can be declared outside the module and package where the sealed class is defined
{
    //this class will be used to contain all the routes
    object RecipeScreen:Screen("recipescreen")//this object is created for RecipeScreen class
    object DetailScreen: Screen(route = "detailscreen")//this object is created for DetailScreen class
    //here in both cases we could have also used 'val' instead of object but to be on safer side we
    // chose to use 'object' to create objects of Screen class



}