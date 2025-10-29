package com.example.papacprojekt.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Hrana(
    @PrimaryKey(autoGenerate = true) val id: Int?,
    @ColumnInfo val pekarskiProizvodi: Double,
    @ColumnInfo val meso: Double,
    @ColumnInfo val slatkisi: Double,
    @ColumnInfo val tjestenina: Double,
    @ColumnInfo val voce: Double,
    @ColumnInfo val povrce: Double,
    @ColumnInfo val ostalo: Double
)

@Entity
data class Auto(
    @PrimaryKey(autoGenerate = true) val id: Int?,
    @ColumnInfo val registracija: Double,
    @ColumnInfo val tehnicki: Double,
    @ColumnInfo val popravak: Double,
    @ColumnInfo val gorivo: Double,
    @ColumnInfo val ostalo: Double
)

@Entity
data class Ciscenje(
    @PrimaryKey(autoGenerate = true) val id: Int?,
    @ColumnInfo val deterdzent: Double,
    @ColumnInfo val sredstvaZaWC: Double,
    @ColumnInfo val sredstvaZaCiscenjePovrsina: Double,
    @ColumnInfo val sveZaUsisavac: Double,
    @ColumnInfo val pranjeRublja: Double,
    @ColumnInfo val ostalo: Double
)

@Entity
data class Rezije(
    @PrimaryKey(autoGenerate = true) val id: Int?,
    @ColumnInfo val voda: Double,
    @ColumnInfo val plin: Double,
    @ColumnInfo val struja: Double,
    @ColumnInfo val stanarina: Double,
    @ColumnInfo val internetITv: Double,
    @ColumnInfo val ostalo: Double
)

@Entity
data class Zabava(
    @PrimaryKey(autoGenerate = true) val id: Int?,
    @ColumnInfo val koncerti: Double,
    @ColumnInfo val kino: Double,
    @ColumnInfo val klub: Double,
    @ColumnInfo val restorani: Double,
    @ColumnInfo val kokteli: Double,
    @ColumnInfo val barovi: Double,
    @ColumnInfo val ostalo: Double
)

@Entity
data class Ostalo(
    @PrimaryKey(autoGenerate = true) val id: Int?,
    @ColumnInfo val ostalo: Double
)
