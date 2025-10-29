package com.example.papacprojekt.view

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.AdapterView
import android.widget.GridView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.example.papacprojekt.R
import com.example.papacprojekt.databinding.ActivityMainBinding
import com.example.papacprojekt.model.BazaPodataka


class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    lateinit var db: BazaPodataka

    lateinit var courseGRV: GridView
    lateinit var courseList: MutableList<GridViewModal>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        db = Room.databaseBuilder(
            applicationContext,
            BazaPodataka::class.java, "data-base"
        )
            .allowMainThreadQueries()
            .build()

        courseGRV = binding.gridView
        courseList = mutableListOf()

        courseList.add(GridViewModal(resources.getString(R.string.hrana), R.drawable.groceries))
        courseList.add(GridViewModal(resources.getString(R.string.auto), R.drawable.car))
        courseList.add(GridViewModal(resources.getString(R.string.ciscenje), R.drawable.cleaning))
        courseList.add(GridViewModal(resources.getString(R.string.rezije), R.drawable.house))
        courseList.add(GridViewModal(resources.getString(R.string.zabava), R.drawable.cocktail))
        courseList.add(GridViewModal(resources.getString(R.string.ostalo), R.drawable.other))


        val courseAdapter = GridViewAdapter(courseList = courseList, this@MainActivity)

        courseGRV.adapter = courseAdapter

        courseGRV.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, CalculationActivity::class.java)
            intent.putExtra("kategorija", courseList[position].courseName)
            startActivity(intent)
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

    private fun showToast(title: CharSequence?) {
        Toast.makeText(this, title, Toast.LENGTH_SHORT).show()
    }
}
