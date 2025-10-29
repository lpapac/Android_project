package com.example.papacprojekt.presenter

import android.content.Context
import com.github.mikephil.charting.data.PieEntry

interface IShowStatsPresenter {
    fun getEntriesHrana(context: Context): List<PieEntry>
    fun getEntriesAuto(context: Context): List<PieEntry>
    fun getEntriesCiscenje(context: Context): List<PieEntry>
    fun getEntriesRezije(context: Context): List<PieEntry>
    fun getEntriesZabava(context: Context): List<PieEntry>
    fun getEntriesOstalo(context: Context): List<PieEntry>
    fun getEntriesAll(context: Context): List<PieEntry>
}