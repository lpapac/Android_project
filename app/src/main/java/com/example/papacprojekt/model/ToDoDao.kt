package com.example.papacprojekt.model

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.RawQuery
import androidx.sqlite.db.SupportSQLiteQuery


@Dao
interface HranaDao {
    @Query("SELECT * FROM Hrana ORDER BY id DESC")
    fun getAll(): MutableList<Hrana>

    @Insert
    fun insertOne(hrana: Hrana)

    @Delete
    fun delete(hrana: Hrana)

    @RawQuery
    fun getSumOfCategory(query: SupportSQLiteQuery): Double

    @Query("SELECT SUM(pekarskiProizvodi + meso + slatkisi + tjestenina + voce + povrce + ostalo) FROM Hrana")
    fun getSumOfAll(): Double
}

@Dao
interface AutoDao {
    @Query("SELECT * FROM Auto ORDER BY id DESC")
    fun getAll(): MutableList<Auto>

    @Insert
    fun insertOne(auto: Auto)

    @Delete
    fun delete(auto: Auto)

    @Query("SELECT SUM(:columnName) FROM Auto")
    fun getSumOfCategory(columnName: String): Double

    @Query("SELECT SUM(registracija + tehnicki + popravak + gorivo + ostalo) FROM Auto")
    fun getSumOfAll(): Double

}

@Dao
interface CiscenjeDao {
    @Query("SELECT * FROM Ciscenje ORDER BY id DESC")
    fun getAll(): MutableList<Ciscenje>

    @Insert
    fun insertOne(ciscenje: Ciscenje)

    @Delete
    fun delete(ciscenje: Ciscenje)

    @Query("SELECT SUM(:columnName) FROM Ciscenje")
    fun getSumOfCategory(columnName: String): Double

    @Query("SELECT SUM(deterdzent + sredstvaZaWC + sredstvaZaCiscenjePovrsina + sveZaUsisavac + pranjeRublja + ostalo) FROM Ciscenje")
    fun getSumOfAll(): Double

}

@Dao
interface RezijeDao {
    @Query("SELECT * FROM Rezije ORDER BY id DESC")
    fun getAll(): MutableList<Rezije>

    @Insert
    fun insertOne(rezijie: Rezije)

    @Delete
    fun delete(rezijie: Rezije)

    @Query("SELECT SUM(:columnName) FROM Rezije")
    fun getSumOfCategory(columnName: String): Double

    @Query("SELECT SUM(voda + plin + struja + stanarina + internetITV + ostalo) FROM Rezije")
    fun getSumOfAll(): Double

}

@Dao
interface ZabavaDao {
    @Query("SELECT * FROM Zabava ORDER BY id DESC")
    fun getAll(): MutableList<Zabava>

    @Insert
    fun insertOne(zabava: Zabava)

    @Delete
    fun delete(zabava: Zabava)

    @Query("SELECT SUM(:columnName) FROM Zabava")
    fun getSumOfCategory(columnName: String): Double

    @Query("SELECT SUM(koncerti + kino + klub + restorani + kokteli + barovi + ostalo) FROM Zabava")
    fun getSumOfAll(): Double

}

@Dao
interface OstaloDao {
    @Query("SELECT * FROM Ostalo ORDER BY id DESC")
    fun getAll(): MutableList<Ostalo>

    @Insert
    fun insertOne(ostalo: Ostalo)

    @Delete
    fun delete(ostalo: Ostalo)

    @Query("SELECT SUM(:columnName) FROM Ostalo")
    fun getSumOfCategory(columnName: String): Double

    @Query("SELECT SUM(ostalo) FROM Ostalo")
    fun getSumOfAll(): Double

}
