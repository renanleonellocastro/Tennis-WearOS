# The app needs no extra keep rules: the stored match is written by the core
# with kotlinx.serialization, whose generated serializers R8 keeps by default.
-keepattributes *Annotation*, InnerClasses
-keep,includedescriptorclasses class io.github.renanleonellocastro.tennis.core.**$$serializer { *; }
-keepclassmembers class io.github.renanleonellocastro.tennis.core.** {
    *** Companion;
}
-keepclasseswithmembers class io.github.renanleonellocastro.tennis.core.** {
    kotlinx.serialization.KSerializer serializer(...);
}
