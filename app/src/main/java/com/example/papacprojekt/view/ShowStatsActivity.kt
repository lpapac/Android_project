package com.example.papacprojekt.view

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.example.papacprojekt.R
import com.example.papacprojekt.databinding.ActivityShowStatsBinding
import com.example.papacprojekt.model.BazaPodataka
import com.example.papacprojekt.presenter.ShowStatsPresenter
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class ShowStatsActivity : AppCompatActivity() {
    lateinit var binding: ActivityShowStatsBinding
    lateinit var db: BazaPodataka
    private lateinit var presenter: ShowStatsPresenter
    lateinit var pieChart: PieChart
    lateinit var spinner: Spinner
    private var selectedSpinnerPosition : Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityShowStatsBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        db = Room.databaseBuilder(
            applicationContext,
            BazaPodataka::class.java, "data-base"
        )
            .allowMainThreadQueries()
            .build()

        pieChart = binding.pieChart
        spinner = binding.statSpinner

        presenter = ShowStatsPresenter(db)

        val items = listOf(resources.getString(R.string.sve), resources.getString(R.string.hrana), resources.getString(
            R.string.auto
        ), resources.getString(R.string.ciscenje), resources.getString(R.string.rezije), resources.getString(
            R.string.zabava
        ), resources.getString(R.string.ostalo))
        val adapter = ArrayAdapter(this, R.layout.spinner_stat_item, items)
        adapter.setDropDownViewResource(R.layout.spinner_stat_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedSpinnerPosition = position
                updateChart()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                selectedSpinnerPosition = 0
                updateChart()
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.back_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.open_home -> {
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun updateChart() {
        val entries: List<PieEntry>
        val colors: List<Int>

        when (selectedSpinnerPosition) {
            1 -> {
                entries = presenter.getEntriesHrana(this)

                colors = listOf(Color.BLUE, Color.GREEN, Color.RED, Color.MAGENTA, Color.rgb(255, 178, 0),
                    Color.rgb(232,0,255), Color.GRAY)
            }

            2 -> {
                entries = presenter.getEntriesAuto(this)

                colors = listOf(Color.BLUE, Color.GREEN, Color.RED, Color.MAGENTA, Color.rgb(255, 178, 0))
            }

            3 -> {
                entries = presenter.getEntriesCiscenje(this)

                colors = listOf(Color.BLUE, Color.GREEN, Color.RED, Color.MAGENTA, Color.rgb(255, 178, 0), Color.rgb(232, 0, 255))
            }

            4 -> {
                entries = presenter.getEntriesRezije(this)

                colors = listOf(Color.BLUE, Color.GREEN, Color.RED, Color.MAGENTA, Color.rgb(255, 178, 0), Color.rgb(232, 0, 255))
            }

            5 -> {
                entries = presenter.getEntriesZabava(this)

                colors = listOf(Color.BLUE, Color.GREEN, Color.RED, Color.MAGENTA, Color.rgb(255, 178, 0), Color.rgb(232, 0, 255), Color.GRAY)
            }

            6 -> {
                entries = presenter.getEntriesOstalo(this)

                colors = listOf(Color.BLUE)
            }

            else ->  {
                entries = presenter.getEntriesAll(this)

                colors = listOf(Color.BLUE, Color.GREEN, Color.RED, Color.MAGENTA, Color.rgb(255, 178, 0),
                    Color.rgb(232,0,255))
            }
        }

        val dataSet = PieDataSet(entries, "Pie Chart")
        dataSet.colors = colors

        val data = PieData(dataSet)
        pieChart.data = data

        pieChart.invalidate() // Refresh chart


    }
}
