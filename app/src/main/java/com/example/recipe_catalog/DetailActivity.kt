package com.example.recipe_catalog

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.recipe_catalog.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private var recipe: Recipe? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        recipe = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("key_recipe", Recipe::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("key_recipe")
        }

        // Set the action bar title and display home button
        supportActionBar?.title = recipe?.name
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        recipe?.let {
            binding.tvDetailName.text = it.name
            binding.tvDetailDescription.text = it.description
            binding.tvDetailIngredients.text = it.ingredients
            binding.tvDetailSteps.text = it.steps
            Glide.with(this)
                .load(it.photo)
                .into(binding.ivDetailPhoto)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_detail, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_share -> {
                recipe?.let {
                    val shareTemplate = getString(R.string.share_template)
                    val shareText = String.format(
                        shareTemplate,
                        it.name,
                        it.ingredients,
                        it.steps
                    )
                    val shareIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, shareText)
                        type = "text/plain"
                    }
                    startActivity(Intent.createChooser(shareIntent, null))
                }
                true
            }
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}