package com.konvert.app.domain.models

data class ConversionResult(
    val fromUnit: UnitDef,
    val toUnit: UnitDef,
    val inputValue: Double,
    val outputValue: Double
)

data class FavoriteConversion(
    val fromUnitId: String,
    val toUnitId: String,
    val category: UnitCategory
)
