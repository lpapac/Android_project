package com.example.papacprojekt.view

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.example.papacprojekt.R
import com.example.papacprojekt.databinding.ActivityCalculationBinding
import com.example.papacprojekt.model.*
import com.example.papacprojekt.presenter.CalculationPresenter

class CalculationActivity : AppCompatActivity() {
    lateinit var binding: ActivityCalculationBinding
    private lateinit var kategorija: String
    private lateinit var presenter: CalculationPresenter
    lateinit var db: BazaPodataka
    private var selectedSpinnerPosition : Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCalculationBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        kategorija = intent.getStringExtra("kategorija") ?: ""
        db = Room.databaseBuilder(
            applicationContext,
            BazaPodataka::class.java, "data-base"
        )
            .allowMainThreadQueries()
            .build()

        binding.imeKateg.text = kategorija

        presenter = CalculationPresenter(db)

        val items = getItemsForCategory(kategorija)
        val adapter = ArrayAdapter(this, R.layout.spinner_item, items)
        adapter.setDropDownViewResource(R.layout.spinner_item)
        binding.selection.adapter = adapter

        binding.selection.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedSpinnerPosition = position
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                selectedSpinnerPosition = 0
            }
        }

        binding.unosBtn.setOnClickListener {
            val price = binding.unosCijene.text.toString().toDoubleOrNull()
            if (price != null) {
                presenter.calculatePrice(kategorija, price, selectedSpinnerPosition, this)
            }
        }
    }

    private fun getItemsForCategory(category: String): List<String> {
        return when (category) {
            resources.getString(R.string.hrana) -> listOf(resources.getString(R.string.pek_pr), resources.getString(
                R.string.meso
            ), resources.getString(R.string.slatk), resources.getString(R.string.tjest), resources.getString(
                R.string.voce
            ), resources.getString(R.string.povrce), resources.getString(R.string.ostalo))
            resources.getString(R.string.auto) -> listOf(resources.getString(R.string.regis), resources.getString(
                R.string.tehnic
            ), resources.getString(R.string.popravak), resources.getString(R.string.gorivo), resources.getString(
                R.string.ostalo
            ))
            resources.getString(R.string.ciscenje) -> listOf(resources.getString(R.string.detr), resources.getString(
                R.string.wc
            ), resources.getString(R.string.sredstva), resources.getString(R.string.usis), resources.getString(
                R.string.rublje
            ), resources.getString(R.string.ostalo))
            resources.getString(R.string.rezije) -> listOf(resources.getString(R.string.voda), resources.getString(
                R.string.plin
            ), resources.getString(R.string.struja), resources.getString(R.string.stan), resources.getString(
                R.string.intitv
            ), resources.getString(R.string.ostalo))
            resources.getString(R.string.zabava) -> listOf(resources.getString(R.string.koncerti), resources.getString(
                R.string.kino
            ), resources.getString(R.string.klub), resources.getString(R.string.restac), resources.getString(
                R.string.koktel
            ), resources.getString(R.string.bar), resources.getString(R.string.ostalo))
            resources.getString(R.string.ostalo) -> listOf(resources.getString(R.string.ostalo))
            else -> listOf()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.activity_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.open_graph -> {
                val intent = Intent(this, ShowStatsActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

}