package com.example.myrecipeapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter

@Composable
fun RecipeScreen(modifier: Modifier = Modifier,//allows any modifier to pass through the function
                 navigateToDetail:( Category)->Unit,
                  viewState:MainViewModel.RecipeState){//we are just declaring the function here
    // but we will implement that somewhere else because the ui doesn't take care of its implementation


    Box(modifier = modifier.fillMaxSize()) {
        when {
            viewState.isLoading -> {
                CircularProgressIndicator(modifier.align(Alignment.Center))//other way of
            // directly passing the modifier

            }
            viewState.error != null -> {
                Text("ERROR OCCURRED ${viewState.error}")
            }
            else ->{
                //display categories
                categoryScreen(viewState.list,navigateToDetail)
            }

        }
    }

}
@Composable
fun categoryScreen(categories: List<Category>,navigateToDetail:( Category)->Unit){//we are just declaring the function here
    // but we will implement that somewhere else because the ui doesn't take care of its implementation
    LazyVerticalGrid(modifier = Modifier.fillMaxSize(), columns = GridCells.Fixed(2)) {
        items(categories){

            categoryItem(category = it,navigateToDetail)//it is saying that iterate the list categories and pass each category
            //to the categoryItem function to populate the grid column
        }
    }
}


//this composable will take care of how each category will look like
@Composable
fun categoryItem(category: Category,navigateToDetail:( Category)->Unit){//we are just declaring the function here
    // but we will implement that somewhere else because the ui doesn't take care of its implementation
    Column(Modifier.padding(8.dp).fillMaxSize()
        .clickable{navigateToDetail(category)},
        horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = rememberAsyncImagePainter(category.strCategoryThumb),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().aspectRatio(1f),



            )

        Text(
            text=category.strCategory,
            color= Color.Black,
            style= TextStyle(fontWeight = FontWeight.Bold),
            modifier=Modifier.padding(top=4.dp)
        )

    }
}