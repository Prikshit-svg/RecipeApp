package com.example.myrecipeapp

import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Retrofit
import retrofit2.http.GET


private val retrofit= Retrofit.Builder().baseUrl("https://www.themealdb.com/api/json/v1/1/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()//it says connect to the base url and convert all the objects from json to kotlin objects
val recipeService=retrofit.create(ApiService::class.java)/*it says use the "GET" to get the
categories.php file which then we will convert into json objects which we then will convert into
kotlin objects
th
*/
interface ApiService{
    @GET("categories.php")
    suspend fun getCategories(): CategoryResponse

}