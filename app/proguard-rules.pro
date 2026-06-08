# Add project specific ProGuard rules if necessary.
# By default, these flags are already set in gradle.

-keepattributes *Annotation*
-keepattributes EnclosingMethod
-keepnames class com.hermes.monitor.model.* { *; }
-keep class com.hermes.monitor.model.** { *; }
