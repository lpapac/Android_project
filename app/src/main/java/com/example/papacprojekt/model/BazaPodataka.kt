package com.example.papacprojekt.model

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        Hrana::class,
        Auto::class,
        Ciscenje::class,
        Rezije::class,
        Zabava::class,
        Ostalo::class
    ],
    version = 1
)
abstract class BazaPodataka : RoomDatabase() {
    abstract fun hranaDao(): HranaDao
    abstract fun autoDao(): AutoDao
    abstract fun ciscenjeDao(): CiscenjeDao
    abstract fun rezijeDao(): RezijeDao
    abstract fun zabavaDao(): ZabavaDao
    abstract fun ostaloDao(): OstaloDao
}
