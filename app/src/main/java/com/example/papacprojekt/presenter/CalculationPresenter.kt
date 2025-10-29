package com.example.papacprojekt.presenter

import android.content.Context
import android.widget.Toast
import com.example.papacprojekt.R
import com.example.papacprojekt.model.Auto
import com.example.papacprojekt.model.BazaPodataka
import com.example.papacprojekt.model.Ciscenje
import com.example.papacprojekt.model.Hrana
import com.example.papacprojekt.model.Ostalo
import com.example.papacprojekt.model.Rezije
import com.example.papacprojekt.model.Zabava

class CalculationPresenter(private val db: BazaPodataka): ICalculationPresenter {
    override fun calculatePrice(kategorija: String, cijena: Double, selectedPosition: Int?, context: Context) {
        when (kategorija) {
            context.resources.getString(R.string.hrana) -> {
                val hrana = Hrana(
                    null,
                    if (selectedPosition == 0) cijena else 0.0,
                    if (selectedPosition == 1) cijena else 0.0,
                    if (selectedPosition == 2) cijena else 0.0,
                    if (selectedPosition == 3) cijena else 0.0,
                    if (selectedPosition == 4) cijena else 0.0,
                    if (selectedPosition == 5) cijena else 0.0,
                    if (selectedPosition == 6) cijena else 0.0
                )
                db.hranaDao().insertOne(hrana)
            }

            context.resources.getString(R.string.auto) -> {
                val auto = Auto(
                    null,
                    if (selectedPosition == 0) cijena else 0.0,
                    if (selectedPosition == 1) cijena else 0.0,
                    if (selectedPosition == 2) cijena else 0.0,
                    if (selectedPosition == 3) cijena else 0.0,
                    if (selectedPosition == 4) cijena else 0.0
                )
                db.autoDao().insertOne(auto)
            }

            context.resources.getString(R.string.ciscenje) -> {
                val ciscenje = Ciscenje(
                    null,
                    if (selectedPosition == 0) cijena else 0.0,
                    if (selectedPosition == 1) cijena else 0.0,
                    if (selectedPosition == 2) cijena else 0.0,
                    if (selectedPosition == 3) cijena else 0.0,
                    if (selectedPosition == 4) cijena else 0.0,
                    if (selectedPosition == 5) cijena else 0.0
                )
                db.ciscenjeDao().insertOne(ciscenje)
            }

            context.resources.getString(R.string.rezije) -> {
                val rezije = Rezije(
                    null,
                    if (selectedPosition == 0) cijena else 0.0,
                    if (selectedPosition == 1) cijena else 0.0,
                    if (selectedPosition == 2) cijena else 0.0,
                    if (selectedPosition == 3) cijena else 0.0,
                    if (selectedPosition == 4) cijena else 0.0,
                    if (selectedPosition == 5) cijena else 0.0
                )
                db.rezijeDao().insertOne(rezije)
            }

            context.resources.getString(R.string.zabava) -> {
                val zabava = Zabava(
                    null,
                    if (selectedPosition == 0) cijena else 0.0,
                    if (selectedPosition == 1) cijena else 0.0,
                    if (selectedPosition == 2) cijena else 0.0,
                    if (selectedPosition == 3) cijena else 0.0,
                    if (selectedPosition == 4) cijena else 0.0,
                    if (selectedPosition == 5) cijena else 0.0,
                    if (selectedPosition == 6) cijena else 0.0
                )
                db.zabavaDao().insertOne(zabava)
            }

            context.resources.getString(R.string.ostalo) -> {
                val ostalo = Ostalo(
                    null,
                    if (selectedPosition == 0) cijena else 0.0
                )
                db.ostaloDao().insertOne(ostalo)
            }

            else -> {
                val toast = Toast.makeText(context, context.resources.getString(R.string.ne_valja), Toast.LENGTH_SHORT)
                toast.show()
            }
        }
    }
}