package com.uog.healthyrecipes.data
import com.uog.healthyrecipes.R
object Recipedata {
    val recipes = listOf(
        recipe(
            id = 1,
            title = "spagetti carbonara",
            description = "italian dish",
            listOf(
                "Item 1",
                "Item 2",
                "Item 3..."
            ),
            R.mipmap.ic_launcher
        )
    )
}