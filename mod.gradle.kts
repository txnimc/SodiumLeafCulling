// This mod's own build logic, applied to every target after its build.<toolchain>.gradle.kts. The other build files
// (build.*.gradle.kts, buildSrc/, settings.gradle.kts, stonecutter.gradle.kts) belong to the template and are replaced
// by a template sync (dev/template.json), so anything only this mod needs goes here or in the gradle.properties files.
//
// Most dependencies on other mods need no code: list maven coordinates in versions/<target>/gradle.properties as
// deps.compile_mods (compile against), deps.dev_mods (present in runClient / runServer and the playtests) and
// deps.dev_mods_client (runClient only: client-only mods such as Sodium).
//
// Loader plugins have no typed accessors in this file, so name configurations as strings; `t` knows the right ones.

val t = extra["target"] as ModTarget

repositories {
    // Sodium Options API for these versions is not published yet: its jars come from the sibling project's dist/ folder
    // (coordinates local:sodium_options_api:<version>+<target>).
    flatDir { dirs(rootProject.file("../sodium-options-api/dist")) }
}

if (t.loader == "fabric") {
    // Dev runs only: ModernFix (it comes with Comparator) can't handle a mod whose files lie in several folders and
    // reports them as missing, such as the playtest's bushy leaf model. A jar has one root and is not affected.
    val option = "mixin.perf.resourcepacks=false"
    val config = file("run/config/modernfix-mixins.properties")
    if (!config.exists() || option !in config.readLines()) {
        config.parentFile.mkdirs()
        config.appendText("$option\n")
    }
}
