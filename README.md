# Sodium Leaf Culling

Smart leaf culling for Sodium and Embeddium: leaves hidden behind other leaves are skipped or drawn as fast solid
blocks. Modes: None, Hollow, Solid and Solid Aggressive.

For Minecraft 26.4.1, 26.3, 26.2, 26.1.2, 1.21.1 (Fabric, NeoForge, with Sodium) and 1.20.1 (Fabric with Sodium, Forge with
Embeddium). With [Sodium Options API](https://modrinth.com/mod/sodium-options-api) installed the mode is in the video
settings; without it, in `config/sodium_leaf_culling.json`. Switches itself off when Xenon is installed.

Build every target with `./gradlew dist`. See `CHANGELOG.md` for changes.
