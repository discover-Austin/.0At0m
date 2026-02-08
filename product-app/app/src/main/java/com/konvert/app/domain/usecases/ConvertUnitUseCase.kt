package com.konvert.app.domain.usecases

import com.konvert.app.domain.models.ConversionResult
import com.konvert.app.domain.models.UnitDef
import javax.inject.Inject

class ConvertUnitUseCase @Inject constructor() {

    operator fun invoke(value: Double, from: UnitDef, to: UnitDef): ConversionResult {
        val baseValue = from.toBase(value)
        val result = to.fromBase(baseValue)
        return ConversionResult(
            fromUnit = from,
            toUnit = to,
            inputValue = value,
            outputValue = result
        )
    }
}
