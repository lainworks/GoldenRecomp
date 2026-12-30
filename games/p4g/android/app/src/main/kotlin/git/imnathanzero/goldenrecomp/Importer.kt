package git.imnathanzero.goldenrecomp

/**
 * JNI bridge to libp4gimport.so (games/p5r/import/p4g_import_jni.cpp),
 * loaded primarily inside ImportService's isolated ":import" process.
 */
object Importer {
    init {
        System.loadLibrary("p4gimport")
    }

    @JvmStatic
    external fun run(
        nspFd: Int,
        nspName: String,
        keysPath: String,
        titleKeysPath: String,
        dataDir: String,
        workDir: String,
        jobs: Int
    ): Int

    @JvmStatic
    external fun installGame(
        nspFd: Int,
        nspName: String,
        updateFd: Int,
        updateName: String,
        keysPath: String,
        titleKeysPath: String,
        installDir: String,
        dataDir: String
    ): Int

    @JvmStatic
    external fun extractControl(
        nspFd: Int,
        nspName: String,
        keysPath: String,
        titleKeysPath: String,
        dataDir: String
    ): Boolean

    @JvmStatic
    external fun progress(): IntArray

    @JvmStatic
    external fun error(): String
}
