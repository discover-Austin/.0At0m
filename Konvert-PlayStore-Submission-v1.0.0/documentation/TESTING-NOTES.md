# Testing Notes

## Unit Tests

### ConvertUnitUseCaseTest (10 tests)
- Meters to feet conversion accuracy
- Celsius to Fahrenheit (100°C → 212°F)
- Fahrenheit to Celsius (32°F → 0°C)
- Kilograms to pounds accuracy
- Same-unit identity conversion
- Zero value handling
- Gigabytes to megabytes (1 GB → 1024 MB)
- Liters to gallons accuracy
- All categories have ≥2 units
- Round-trip conversion preserves value

### NumberFormatterTest (4 tests)
- Zero formatting
- Large number comma formatting
- Small decimal formatting
- Negative number formatting

## Manual Test Cases

### Core Conversion Flow
1. Launch app → onboarding screen appears
2. Tap "Get Started" → main screen, LENGTH selected
3. Enter "100" → result updates live
4. Change from "Meter" to "Kilometer" → result recalculates
5. Tap swap button → units swap, result recalculates
6. Tap copy → result copied to clipboard

### Category Switching
1. Tap "Weight" chip → units change to weight units
2. Tap "Temperature" chip → units change to temperature units
3. Previous input clears on category switch

### Favorites
1. Tap heart icon → conversion saved as favorite
2. Tap heart icon again → favorite removed

### Settings
1. Tap settings gear → settings screen
2. Tap "Dark" → theme changes to dark
3. Tap "Light" → theme changes to light
4. Tap "System default" → follows system theme
5. Tap "Privacy Policy" → privacy policy screen
6. Tap "Open Source Licenses" → licenses screen
7. Version number matches build config

### Edge Cases
1. Enter very large number (999999999999) → formats correctly
2. Enter very small number (0.0000001) → displays scientific notation
3. Enter invalid text → shows error, no crash
4. Rotate device → state preserved
5. Kill and restart app → last category remembered
