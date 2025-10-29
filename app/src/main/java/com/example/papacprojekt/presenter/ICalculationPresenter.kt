package com.example.papacprojekt.presenter

import android.content.Context

interface ICalculationPresenter {
    fun calculatePrice(kategorija: String, cijena: Double, selectedPosition: Int?, context: Context)
}