package com.example.myrecipeapp

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.State
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MainViewModel: ViewModel ()//it's function is to get the data from Data side and pass it to the UI
{
    private val _categoryState=mutableStateOf(RecipeState())
    val categoryState: State<RecipeState> = _categoryState
    init {
        fetchCategories()
    }
    fun fetchCategories(){
        viewModelScope.launch {//it is a coroutine by using which we can call the suspend function
            try {
                val response=recipeService.getCategories()
                _categoryState.value=_categoryState.value.copy(
                    list=response.categories ,
                    isLoading = false,
                    error = null)
            }catch(e:Exception){
                _categoryState.value=_categoryState.value.copy(
            isLoading = false,
            error = "Error fetching Categories ${e.message}")}
        }
        }

    data class RecipeState(
        val isLoading: Boolean = true,
        val list: List<Category> =emptyList(),
        val error: String? = null
    )
        }




