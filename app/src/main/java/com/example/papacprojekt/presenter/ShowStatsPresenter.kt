package com.example.papacprojekt.presenter

import android.content.Context
import androidx.sqlite.db.SimpleSQLiteQuery
import com.example.papacprojekt.R
import com.example.papacprojekt.model.BazaPodataka
import com.github.mikephil.charting.data.PieEntry

class ShowStatsPresenter(private val db: BazaPodataka): IShowStatsPresenter {
    private fun getFloatValue(col: String, tab: String): Float {
        val query = SimpleSQLiteQuery("SELECT SUM($col) FROM $tab")
        return db.hranaDao().getSumOfCategory(query).toFloat()
    }

    override fun getEntriesHrana(context: Context): List<PieEntry> {
        val sumFloat: Float = db.hranaDao().getSumOfAll().toFloat()
        return listOf(
            PieEntry(getFloatValue("pekarskiProizvodi", "Hrana") / sumFloat * 100f, context.resources.getString(
                R.string.pek_pr
            )),
            PieEntry(getFloatValue("meso", "Hrana") / sumFloat * 100f, context.resources.getString(R.string.meso)),
            PieEntry(getFloatValue("slatkisi", "Hrana") / sumFloat * 100f, context.resources.getString(
                R.string.slatk
            )),
            PieEntry(getFloatValue("tjestenina", "Hrana") / sumFloat * 100f, context.resources.getString(
                R.string.tjest
            )),
            PieEntry(getFloatValue("voce", "Hrana") / sumFloat * 100f, context.resources.getString(R.string.voce)),
            PieEntry(getFloatValue("povrce", "Hrana") / sumFloat * 100f, context.resources.getString(
                R.string.povrce
            )),
            PieEntry(getFloatValue("ostalo", "Hrana") / sumFloat * 100f, context.resources.getString(
                R.string.ostalo
            )),
        )
    }

    override fun getEntriesAuto(context: Context): List<PieEntry> {
        val sumFloat: Float = db.autoDao().getSumOfAll().toFloat()
        return listOf(
            PieEntry(getFloatValue("registracija", "Auto") / sumFloat * 100f, context.resources.getString(
                R.string.regis
            )),
            PieEntry(getFloatValue("tehnicki", "Auto") / sumFloat * 100f, context.resources.getString(
                R.string.tehnic
            )),
            PieEntry(getFloatValue("popravak", "Auto") / sumFloat * 100f, context.resources.getString(
                R.string.popravak
            )),
            PieEntry(getFloatValue("gorivo", "Auto") / sumFloat * 100f, context.resources.getString(
                R.string.gorivo
            )),
            PieEntry(getFloatValue("ostalo", "Auto") / sumFloat * 100f, context.resources.getString(
                R.string.ostalo
            )),
        )
    }

    override fun getEntriesZabava(context: Context): List<PieEntry> {
        val sumFloat: Float = db.zabavaDao().getSumOfAll().toFloat()
        return listOf(
            PieEntry(getFloatValue("koncerti", "Zabava") / sumFloat * 100f, context.resources.getString(
                R.string.koncerti
            )),
            PieEntry(getFloatValue("kino", "Zabava") / sumFloat * 100f, context.resources.getString(
                R.string.kino
            )),
            PieEntry(getFloatValue("klub", "Zabava") / sumFloat * 100f, context.resources.getString(
                R.string.klub
            )),
            PieEntry(getFloatValue("restorani", "Zabava") / sumFloat * 100f, context.resources.getString(
                R.string.restac
            )),
            PieEntry(getFloatValue("kokteli", "Zabava") / sumFloat * 100f, context.resources.getString(
                R.string.koktel
            )),
            PieEntry(getFloatValue("barovi", "Zabava") / sumFloat * 100f, context.resources.getString(
                R.string.bar
            )),
            PieEntry(getFloatValue("ostalo", "Zabava") / sumFloat * 100f, context.resources.getString(
                R.string.ostalo
            )),
        )
    }

    override fun getEntriesRezije(context: Context): List<PieEntry> {
        val sumFloat: Float = db.rezijeDao().getSumOfAll().toFloat()
        return listOf(
            PieEntry(getFloatValue("voda", "Rezije") / sumFloat * 100f, context.resources.getString(
                R.string.voda
            )),
            PieEntry(getFloatValue("plin", "Rezije") / sumFloat * 100f, context.resources.getString(
                R.string.plin
            )),
            PieEntry(getFloatValue("struja", "Rezije") / sumFloat * 100f, context.resources.getString(
                R.string.struja
            )),
            PieEntry(getFloatValue("stanarina", "Rezije") / sumFloat * 100f, context.resources.getString(
                R.string.stan
            )),
            PieEntry(getFloatValue("internetITv", "Rezije") / sumFloat * 100f, context.resources.getString(
                R.string.intitv
            )),
            PieEntry(getFloatValue("ostalo", "Rezije") / sumFloat * 100f, context.resources.getString(
                R.string.ostalo
            )),
        )
    }

    override fun getEntriesCiscenje(context: Context): List<PieEntry> {
        val sumFloat: Float = db.ciscenjeDao().getSumOfAll().toFloat()
        return listOf(
            PieEntry(getFloatValue("deterdzent", "Ciscenje") / sumFloat * 100f, context.resources.getString(
                R.string.detr
            )),
            PieEntry(getFloatValue("sredstvaZaWC", "Ciscenje") / sumFloat * 100f, context.resources.getString(
                R.string.wc
            )),
            PieEntry(getFloatValue("sredstvaZaCiscenjePovrsina", "Ciscenje") / sumFloat * 100f, context.resources.getString(
                R.string.sredstva
            )),
            PieEntry(getFloatValue("sveZaUsisavac", "Ciscenje") / sumFloat * 100f, context.resources.getString(
                R.string.usis
            )),
            PieEntry(getFloatValue("pranjeRublja", "Ciscenje") / sumFloat * 100f, context.resources.getString(
                R.string.rublje
            )),
            PieEntry(getFloatValue("ostalo", "Ciscenje") / sumFloat * 100f, context.resources.getString(
                R.string.ostalo
            )),
        )
    }

    override fun getEntriesOstalo(context: Context): List<PieEntry> {
        val sumFloat: Float = db.ostaloDao().getSumOfAll().toFloat()
        return listOf(
            PieEntry(getFloatValue("ostalo", "Ostalo") / sumFloat * 100f, context.resources.getString(
                R.string.ostalo
            ))
        )
    }

    override fun getEntriesAll(context: Context): List<PieEntry> {
        val sum = db.zabavaDao().getSumOfAll() + db.hranaDao().getSumOfAll() + db.autoDao().getSumOfAll() +
                db.ostaloDao().getSumOfAll() + db.ciscenjeDao().getSumOfAll() + db.rezijeDao().getSumOfAll()
        return listOf(
            PieEntry(db.hranaDao().getSumOfAll().toFloat() / sum.toFloat() * 100f, context.resources.getString(
                R.string.hrana
            )),
            PieEntry(db.autoDao().getSumOfAll().toFloat() / sum.toFloat() * 100f, context.resources.getString(
                R.string.auto
            )),
            PieEntry(db.ciscenjeDao().getSumOfAll().toFloat() / sum.toFloat() * 100f, context.resources.getString(
                R.string.ciscenje
            )),
            PieEntry(db.rezijeDao().getSumOfAll().toFloat() / sum.toFloat() * 100f, context.resources.getString(
                R.string.rezije
            )),
            PieEntry(db.zabavaDao().getSumOfAll().toFloat() / sum.toFloat() * 100f, context.resources.getString(
                R.string.zabava
            )),
            PieEntry(db.ostaloDao().getSumOfAll().toFloat() / sum.toFloat() * 100f, context.resources.getString(
                R.string.ostalo
            )),
        )
    }
}