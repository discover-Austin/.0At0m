package com.konvert.app.domain.usecases

import com.konvert.app.domain.models.UnitCategory
import com.konvert.app.domain.models.UnitRegistry
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class ConvertUnitUseCaseTest {

    private lateinit var useCase: ConvertUnitUseCase

    @Before
    fun setup() {
        useCase = ConvertUnitUseCase()
    }

    @Test
    fun `convert meters to feet`() {
        val m = UnitRegistry.getUnitById("m")!!
        val ft = UnitRegistry.getUnitById("ft")!!
        val result = useCase(1.0, m, ft)
        assertEquals(3.28084, result.outputValue, 0.001)
    }

    @Test
    fun `convert celsius to fahrenheit`() {
        val c = UnitRegistry.getUnitById("c")!!
        val f = UnitRegistry.getUnitById("f")!!
        val result = useCase(100.0, c, f)
        assertEquals(212.0, result.outputValue, 0.001)
    }

    @Test
    fun `convert fahrenheit to celsius`() {
        val f = UnitRegistry.getUnitById("f")!!
        val c = UnitRegistry.getUnitById("c")!!
        val result = useCase(32.0, f, c)
        assertEquals(0.0, result.outputValue, 0.001)
    }

    @Test
    fun `convert kilograms to pounds`() {
        val kg = UnitRegistry.getUnitById("kg")!!
        val lb = UnitRegistry.getUnitById("lb")!!
        val result = useCase(1.0, kg, lb)
        assertEquals(2.20462, result.outputValue, 0.001)
    }

    @Test
    fun `convert same unit returns same value`() {
        val m = UnitRegistry.getUnitById("m")!!
        val result = useCase(42.0, m, m)
        assertEquals(42.0, result.outputValue, 0.001)
    }

    @Test
    fun `convert zero returns zero`() {
        val km = UnitRegistry.getUnitById("km")!!
        val mi = UnitRegistry.getUnitById("mi")!!
        val result = useCase(0.0, km, mi)
        assertEquals(0.0, result.outputValue, 0.001)
    }

    @Test
    fun `convert gigabytes to megabytes`() {
        val gb = UnitRegistry.getUnitById("gb")!!
        val mb = UnitRegistry.getUnitById("mb")!!
        val result = useCase(1.0, gb, mb)
        assertEquals(1024.0, result.outputValue, 0.001)
    }

    @Test
    fun `convert liters to gallons`() {
        val l = UnitRegistry.getUnitById("l")!!
        val gal = UnitRegistry.getUnitById("gal")!!
        val result = useCase(3.78541, l, gal)
        assertEquals(1.0, result.outputValue, 0.001)
    }

    @Test
    fun `all categories have at least 2 units`() {
        UnitCategory.entries.forEach { category ->
            val units = UnitRegistry.getUnitsForCategory(category)
            assert(units.size >= 2) { "${category.name} has fewer than 2 units" }
        }
    }

    @Test
    fun `round trip conversion preserves value`() {
        val km = UnitRegistry.getUnitById("km")!!
        val mi = UnitRegistry.getUnitById("mi")!!
        val forward = useCase(100.0, km, mi)
        val back = useCase(forward.outputValue, mi, km)
        assertEquals(100.0, back.outputValue, 0.0001)
    }
}
