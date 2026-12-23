# MintMod

Minecraft Java mod for Fabric 1.21.11 (Java 21).

## Features
- Mint block and mint item.
- Mojito drink item.
- Drinking mojito grants Strength I and Speed I for 30 seconds.
- Russian and English item names.

## Crafting
The intended recipe is a water bucket + mint sprig -> mojito. A crafting recipe JSON will be added after confirming the exact 1.21.11 recipe format and testing it against the target mappings.

## Build
Run `./gradlew build` (or `gradlew.bat build` on Windows). The JAR is written to `build/libs/`.

## Status
Initial source scaffold. The 1.21.11 dependency coordinates and API compatibility have not yet been verified by a successful build. The texture PNGs are placeholders to be authored; replace files under `assets/mintmod/textures/` before release.
