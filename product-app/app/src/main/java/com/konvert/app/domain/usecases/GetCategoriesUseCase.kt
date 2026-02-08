package com.konvert.app.domain.usecases

import com.konvert.app.domain.models.UnitCategory
import com.konvert.app.domain.models.UnitDef
import com.konvert.app.domain.models.UnitRegistry
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor() {

    fun getCategories(): List<UnitCategory> = UnitRegistry.getAllCategories()

    fun getUnitsForCategory(category: UnitCategory): List<UnitDef> =
        UnitRegistry.getUnitsForCategory(category)
}
