package com.alzhecare.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.ViewModelProvider
import com.alzhecare.viewmodel.AlzheCareViewModel
import com.alzhecare.R
import com.alzhecare.model.Article
import com.google.android.material.card.MaterialCardView
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class ArticlesActivity : AppCompatActivity() {
    private lateinit var viewModel: AlzheCareViewModel
    private lateinit var status: TextView
    private lateinit var list: LinearLayout
    private lateinit var categoryContainer: LinearLayout
    private lateinit var searchInput: EditText
    private val selectedCategories = mutableSetOf<Int>()
    private var searchJob: Job? = null
    private var articlesJob: Job? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_articles)
        viewModel = ViewModelProvider(this)[AlzheCareViewModel::class.java]
        status = findViewById(R.id.txtStatus)
        list = findViewById(R.id.articleContainer)
        categoryContainer = findViewById(R.id.categoryContainer)
        searchInput = findViewById(R.id.etSearch)
        searchInput.doAfterTextChanged { text ->
            searchJob?.cancel()
            searchJob = lifecycleScope.launch {
                kotlinx.coroutines.delay(350)
                loadArticles(
                text?.toString().orEmpty()
                )
            }
        }
        loadCategories()
        loadArticles()
    }

    private fun loadCategories() = lifecycleScope.launch {
        try {
            val categories = viewModel.categories()
            categoryContainer.removeAllViews()
            categories.forEach { category ->
                val check = CheckBox(this@ArticlesActivity).apply {
                    text = category.nombre
                    buttonTintList =
                        android.content.res.ColorStateList.valueOf(getColor(R.color.primary))
                    setOnCheckedChangeListener { _, checked ->
                        if (checked)
                            selectedCategories.add(category.idCategoria)
                        else selectedCategories.remove(
                            category.idCategoria
                        )
                        searchJob?.cancel()
                        loadArticles(searchInput.text.toString())
                    }
                }
                categoryContainer.addView(check)
            }
        } catch (e: Exception) {
            status.text = e.message ?: "No se han podido cargar las categorías."
        }
    }

    private fun loadArticles(query: String = "") {
        articlesJob?.cancel()
        val categoryIds = selectedCategories.toList()
        articlesJob = lifecycleScope.launch {
            status.text = "Cargando contenidos…"
            try {
                val articles = viewModel.articles(query, categoryIds)
                renderArticles(articles)
            } catch (e: Exception) {
                if (e !is kotlinx.coroutines.CancellationException) {
                    status.text = e.message ?: "No se han podido cargar los artículos."
                }
            }
        }
    }

    private fun renderArticles(articles: List<Article>) {
        list.removeAllViews()
        status.text =
            if (articles.isEmpty())
                "No hay artículos que coincidan con la búsqueda."
            else
                "${articles.size} artículos"

        articles.forEach { article ->
            val card = MaterialCardView(this).apply {
                radius = 22f
                cardElevation = 2f
                setCardBackgroundColor(getColor(R.color.white))
                useCompatPadding = true
                setContentPadding(18, 14, 18, 14)
            }
            val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            content.addView(TextView(this).apply {
                text = article.titulo
                textSize = 18f

                setTextColor(getColor(R.color.text_primary))

                setTypeface(
                null,
                android.graphics.Typeface.BOLD
                )
            })

            content.addView(TextView(this).apply {
                text = article.contenido.take(150)
                    .let { if (article.contenido.length > 150) "$it…" else it }
                textSize = 14f

                setTextColor(getColor(R.color.text_primary))
                setPadding(0, 8, 0, 8)
            })

            content.addView(TextView(this).apply {
                text = article.categorias.joinToString(" · ") { it.nombre }
                textSize = 12f

                setTextColor(getColor(R.color.primary))
            })

            card.addView(content)
            card.setOnClickListener { showArticle(article) }
            list.addView(
                card,
                LinearLayout.LayoutParams(
                    -1,
                    -2).apply { bottomMargin = 12 }
            )
        }
    }

    private fun showArticle(article: Article) {
        val view = TextView(this).apply {
            text = article.contenido
            textSize = 16f
            setTextColor(getColor(R.color.text_primary))
            setPadding(24, 8, 24, 8)
        }
        val scroll = ScrollView(this).apply { addView(view) }
        android.app.AlertDialog.Builder(this)
            .setTitle(article.titulo)
            .setView(scroll)
            .setPositiveButton("Cerrar", null)
            .show()
    }
}
