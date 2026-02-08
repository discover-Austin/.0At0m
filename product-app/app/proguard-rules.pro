# Konvert ProGuard Rules

# Keep Hilt generated code
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper { *; }

# Keep Compose
-dontwarn androidx.compose.**

# Keep data classes used in DataStore
-keep class com.konvert.app.domain.models.** { *; }
