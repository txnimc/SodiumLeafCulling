# Changelog

## 2.0.0

- Now for Minecraft 26.3, 26.1.2, 1.21.1 and 1.20.1 (Fabric and NeoForge, Forge on 1.20.1 with Embeddium), rebuilt on the new mod template.
- Works on 1.20.1 for the first time, with Sodium 0.5 on Fabric and Embeddium on Forge.
- Works with current Sodium: 0.8 on 1.21.1 and 0.9 on 26.x.
- Switches itself off when Xenon is installed, which has its own leaf culling.
- The mode is now set on a "Leaves" page in the video settings through Sodium Options API (optional), and stored in `config/sodium_leaf_culling.json`. It starts at Solid Aggressive again after updating.
- Needs no Fabric API and no MixinSquared any more. MoreCulling's leaf culling is no longer switched off by this mod: turn one of the two off yourself if you use both.
- Fixed: in the Solid modes a leaf next to a non-solid block could be treated as enclosed.
- The mod id is now `sodium_leaf_culling` (was `sodiumleafculling`).

## 1.0.1

- Fixed crash with latest Sodium
