# Keep Compose and MVVM classes minimal while removing debug logs in release
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
    public static int i(...);
}

# Keep Android Auto CarAppService entry point
-keep class com.xl7connect.car.XL7CarAppService { *; }

