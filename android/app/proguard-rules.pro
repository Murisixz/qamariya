# JavaScript bridge used by the 3D scene viewer
-keepclassmembers class io.github.qamariya.ui.scene.SceneBridge { @android.webkit.JavascriptInterface <methods>; }
-keepattributes JavascriptInterface
# kotlinx.serialization (navigation routes)
-keepattributes *Annotation*, InnerClasses
-keepclassmembers @kotlinx.serialization.Serializable class ** { *** Companion; kotlinx.serialization.KSerializer serializer(...); }
-keep class com.caverock.androidsvg.** { *; }
-dontwarn com.caverock.androidsvg.**
