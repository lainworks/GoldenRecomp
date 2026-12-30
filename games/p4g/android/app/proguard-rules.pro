# Keep JNI bridge class and native methods invoked by libp4gimport.so
-keep class git.imnathanzero.goldenrecomp.Importer {
    public static native <methods>;
    native <methods>;
}
-keep class git.imnathanzero.goldenrecomp.ControllerMotionBridge { *; }
-keep class git.imnathanzero.goldenrecomp.GameBridge {
    public static native <methods>;
    native <methods>;
}

# Keep Android entry points declared in AndroidManifest.xml
-keep public class git.imnathanzero.goldenrecomp.Launcher { *; }
-keep public class git.imnathanzero.goldenrecomp.GameActivity { *; }
-keep public class git.imnathanzero.goldenrecomp.ImportService { *; }
-keep public class git.imnathanzero.goldenrecomp.ControlsEditor { *; }
-keep public class git.imnathanzero.goldenrecomp.LogProvider { *; }
