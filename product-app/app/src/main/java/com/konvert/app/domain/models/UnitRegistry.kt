package com.konvert.app.domain.models

object UnitRegistry {

    private val allUnits: List<UnitDef> = buildList {
        // Length (base: meters)
        add(UnitDef("mm", "Millimeter", "mm", UnitCategory.LENGTH, { it / 1000.0 }, { it * 1000.0 }))
        add(UnitDef("cm", "Centimeter", "cm", UnitCategory.LENGTH, { it / 100.0 }, { it * 100.0 }))
        add(UnitDef("m", "Meter", "m", UnitCategory.LENGTH, { it }, { it }))
        add(UnitDef("km", "Kilometer", "km", UnitCategory.LENGTH, { it * 1000.0 }, { it / 1000.0 }))
        add(UnitDef("in", "Inch", "in", UnitCategory.LENGTH, { it * 0.0254 }, { it / 0.0254 }))
        add(UnitDef("ft", "Foot", "ft", UnitCategory.LENGTH, { it * 0.3048 }, { it / 0.3048 }))
        add(UnitDef("yd", "Yard", "yd", UnitCategory.LENGTH, { it * 0.9144 }, { it / 0.9144 }))
        add(UnitDef("mi", "Mile", "mi", UnitCategory.LENGTH, { it * 1609.344 }, { it / 1609.344 }))

        // Weight (base: grams)
        add(UnitDef("mg", "Milligram", "mg", UnitCategory.WEIGHT, { it / 1000.0 }, { it * 1000.0 }))
        add(UnitDef("g", "Gram", "g", UnitCategory.WEIGHT, { it }, { it }))
        add(UnitDef("kg", "Kilogram", "kg", UnitCategory.WEIGHT, { it * 1000.0 }, { it / 1000.0 }))
        add(UnitDef("oz", "Ounce", "oz", UnitCategory.WEIGHT, { it * 28.3495 }, { it / 28.3495 }))
        add(UnitDef("lb", "Pound", "lb", UnitCategory.WEIGHT, { it * 453.592 }, { it / 453.592 }))
        add(UnitDef("ton", "Metric Ton", "t", UnitCategory.WEIGHT, { it * 1_000_000.0 }, { it / 1_000_000.0 }))

        // Temperature (base: Celsius)
        add(UnitDef("c", "Celsius", "\u00B0C", UnitCategory.TEMPERATURE, { it }, { it }))
        add(UnitDef("f", "Fahrenheit", "\u00B0F", UnitCategory.TEMPERATURE, { (it - 32.0) * 5.0 / 9.0 }, { it * 9.0 / 5.0 + 32.0 }))
        add(UnitDef("k", "Kelvin", "K", UnitCategory.TEMPERATURE, { it - 273.15 }, { it + 273.15 }))

        // Volume (base: milliliters)
        add(UnitDef("ml", "Milliliter", "mL", UnitCategory.VOLUME, { it }, { it }))
        add(UnitDef("l", "Liter", "L", UnitCategory.VOLUME, { it * 1000.0 }, { it / 1000.0 }))
        add(UnitDef("tsp", "Teaspoon", "tsp", UnitCategory.VOLUME, { it * 4.929 }, { it / 4.929 }))
        add(UnitDef("tbsp", "Tablespoon", "tbsp", UnitCategory.VOLUME, { it * 14.787 }, { it / 14.787 }))
        add(UnitDef("floz", "Fluid Ounce", "fl oz", UnitCategory.VOLUME, { it * 29.574 }, { it / 29.574 }))
        add(UnitDef("cup", "Cup", "cup", UnitCategory.VOLUME, { it * 236.588 }, { it / 236.588 }))
        add(UnitDef("pt", "Pint", "pt", UnitCategory.VOLUME, { it * 473.176 }, { it / 473.176 }))
        add(UnitDef("qt", "Quart", "qt", UnitCategory.VOLUME, { it * 946.353 }, { it / 946.353 }))
        add(UnitDef("gal", "Gallon", "gal", UnitCategory.VOLUME, { it * 3785.41 }, { it / 3785.41 }))

        // Speed (base: meters per second)
        add(UnitDef("ms", "Meters/sec", "m/s", UnitCategory.SPEED, { it }, { it }))
        add(UnitDef("kmh", "Kilometers/hr", "km/h", UnitCategory.SPEED, { it / 3.6 }, { it * 3.6 }))
        add(UnitDef("mph", "Miles/hr", "mph", UnitCategory.SPEED, { it * 0.44704 }, { it / 0.44704 }))
        add(UnitDef("kn", "Knots", "kn", UnitCategory.SPEED, { it * 0.514444 }, { it / 0.514444 }))

        // Area (base: square meters)
        add(UnitDef("sqmm", "Square Millimeter", "mm\u00B2", UnitCategory.AREA, { it / 1_000_000.0 }, { it * 1_000_000.0 }))
        add(UnitDef("sqcm", "Square Centimeter", "cm\u00B2", UnitCategory.AREA, { it / 10_000.0 }, { it * 10_000.0 }))
        add(UnitDef("sqm", "Square Meter", "m\u00B2", UnitCategory.AREA, { it }, { it }))
        add(UnitDef("sqkm", "Square Kilometer", "km\u00B2", UnitCategory.AREA, { it * 1_000_000.0 }, { it / 1_000_000.0 }))
        add(UnitDef("sqin", "Square Inch", "in\u00B2", UnitCategory.AREA, { it * 0.00064516 }, { it / 0.00064516 }))
        add(UnitDef("sqft", "Square Foot", "ft\u00B2", UnitCategory.AREA, { it * 0.092903 }, { it / 0.092903 }))
        add(UnitDef("acre", "Acre", "ac", UnitCategory.AREA, { it * 4046.86 }, { it / 4046.86 }))
        add(UnitDef("ha", "Hectare", "ha", UnitCategory.AREA, { it * 10_000.0 }, { it / 10_000.0 }))

        // Time (base: seconds)
        add(UnitDef("msec", "Millisecond", "ms", UnitCategory.TIME, { it / 1000.0 }, { it * 1000.0 }))
        add(UnitDef("sec", "Second", "s", UnitCategory.TIME, { it }, { it }))
        add(UnitDef("min", "Minute", "min", UnitCategory.TIME, { it * 60.0 }, { it / 60.0 }))
        add(UnitDef("hr", "Hour", "hr", UnitCategory.TIME, { it * 3600.0 }, { it / 3600.0 }))
        add(UnitDef("day", "Day", "d", UnitCategory.TIME, { it * 86400.0 }, { it / 86400.0 }))
        add(UnitDef("wk", "Week", "wk", UnitCategory.TIME, { it * 604800.0 }, { it / 604800.0 }))

        // Data (base: bytes)
        add(UnitDef("bit", "Bit", "b", UnitCategory.DATA, { it / 8.0 }, { it * 8.0 }))
        add(UnitDef("byte", "Byte", "B", UnitCategory.DATA, { it }, { it }))
        add(UnitDef("kb", "Kilobyte", "KB", UnitCategory.DATA, { it * 1024.0 }, { it / 1024.0 }))
        add(UnitDef("mb", "Megabyte", "MB", UnitCategory.DATA, { it * 1_048_576.0 }, { it / 1_048_576.0 }))
        add(UnitDef("gb", "Gigabyte", "GB", UnitCategory.DATA, { it * 1_073_741_824.0 }, { it / 1_073_741_824.0 }))
        add(UnitDef("tb", "Terabyte", "TB", UnitCategory.DATA, { it * 1_099_511_627_776.0 }, { it / 1_099_511_627_776.0 }))
    }

    fun getUnitsForCategory(category: UnitCategory): List<UnitDef> =
        allUnits.filter { it.category == category }

    fun getUnitById(id: String): UnitDef? =
        allUnits.find { it.id == id }

    fun getAllCategories(): List<UnitCategory> = UnitCategory.entries
}
