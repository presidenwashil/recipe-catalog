package com.example.recipe_catalog

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var rvRecipes: RecyclerView
    private val list = ArrayList<Recipe>()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)

        rvRecipes = findViewById(R.id.rv_recipes)
        rvRecipes.setHasFixedSize(true)

        list.addAll(getListRecipes())
        showRecycleList()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_about -> {
                val intent = Intent(this@MainActivity, AboutActivity::class.java)
                startActivity(intent)
            }
        }
        return super.onOptionsItemSelected(item)
    }

    private fun getListRecipes(): ArrayList<Recipe> {
        val dataName = resources.getStringArray(R.array.data_name)
        val dataDescription = resources.getStringArray(R.array.data_description)
        val dataPhoto = resources.getStringArray(R.array.data_photo)
        val dataIngredients = resources.getStringArray(R.array.data_ingredients)
        val dataSteps = resources.getStringArray(R.array.data_steps)
        val listRecipe = ArrayList<Recipe>()
        for (i in dataName.indices) {
            val recipe = Recipe(dataName[i], dataDescription[i], dataPhoto[i], dataIngredients[i], dataSteps[i])
            listRecipe.add(recipe)
        }
        return listRecipe
    }

    private fun showRecycleList() {
        rvRecipes.layoutManager = LinearLayoutManager(this)
        val listRecipeAdapter = ListRecipeAdapter(list)
        rvRecipes.adapter = listRecipeAdapter

        listRecipeAdapter.setOnItemClickCallback(object : ListRecipeAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Recipe) {
                showSelectedRecipe(data)
            }
        })
    }

    private fun showSelectedRecipe(recipe: Recipe) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("key_recipe", recipe)
        startActivity(intent)
    }
}