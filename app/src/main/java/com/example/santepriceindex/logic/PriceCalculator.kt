package com.example.santepriceindex.logic

import kotlin.math.ceil

object PriceCalculator {
    fun calculateRRP(
        mandiPrice: Double,
        transportPerKg: Double,
        profitMarginPercentage: Double,
        wastePercentage: Double 
    ): Double {
        // Cost after accounting for loss/waste
        val effectiveCost = (mandiPrice + transportPerKg) / (1 - (wastePercentage / 100))
        val suggestedPrice = effectiveCost * (1 + (profitMarginPercentage / 100))
        return ceil(suggestedPrice)
    }
}
