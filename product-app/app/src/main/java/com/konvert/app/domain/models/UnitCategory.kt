package com.konvert.app.domain.models

enum class UnitCategory(val displayName: String, val icon: String) {
    LENGTH("Length", "straighten"),
    WEIGHT("Weight", "scale"),
    TEMPERATURE("Temperature", "thermostat"),
    VOLUME("Volume", "water_drop"),
    SPEED("Speed", "speed"),
    AREA("Area", "square_foot"),
    TIME("Time", "schedule"),
    DATA("Data", "storage");
}
