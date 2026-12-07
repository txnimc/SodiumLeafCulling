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
    // Sodium Options API 2.0.0 is not published yet: its jars come from the sibling project's dist/ folder
    // (coordinates local:sodium_options_api:<version>+<target>). Replace with the Modrinth coordinates once it is released.
    flatDir { dirs(rootProject.file("../sodium-options-api/dist")) }
}

if (t.loader == "fabric" && t.matches("<1.21")) {
    // Sodium 0.5 refuses to start on any LWJGL but 3.3.1; Loom's dev runs use a 3.3.2 snapshot. Dev runs only.
    tasks.withType<JavaExec>().configureEach { systemProperty("sodium.checks.issue2561", "false") }
}
