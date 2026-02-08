package com.konvert.app.domain.models

data class UnitDef(
    val id: String,
    val name: String,
    val abbreviation: String,
    val category: UnitCategory,
    val toBase: (Double) -> Double,
    val fromBase: (Double) -> Double
)
