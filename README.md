# Sound Pitch Expansion

Client-side Minecraft mod that replaces the vanilla sound pitch clamp with the pitch requested by the sound instance.

## Compatibility target

The project target is Minecraft **1.16.5 through the latest stable release**. Loader support is scoped to versions where the loader exists.

| Build target | Loader | Minecraft | Java | State |
|---|---|---:|---:|---|
| `fabric-legacy` | Fabric | 1.16.5 | 8 | Build target added |
| `forge-1.16.5` | Forge | 1.16.5 | 8 | Build target added |
| `fabric-modern` | Fabric | 1.21.1 | 21 | Initial source added |
| `fabric-26` | Fabric | 26.4.1 (latest stable) | 25 | Build target added |
| `forge-1.20.1` | Forge | 1.20.1 | 17 | Build target added |
| `neoforge-1.21.1` | NeoForge | 1.21.1 | 21 | Build target added |
| `forge-26.4.1` | Forge | 26.4.1 | 25 | Build target added; CI pending |
| `neoforge-26.4.1` | NeoForge | 26.4.1 (beta loader) | 25 | Build target added; CI pending |

## Configuration

First launch creates `config/sound-pitch-expansion.properties`:

```properties
enabled=true
```

- `true`: bypass the vanilla 0.5–2.0 pitch clamp.
- `false`: preserve vanilla pitch calculation.
- The file is read once during mod initialization. Restart after editing.
- Non-finite and non-positive pitch values are rejected; the vanilla result is retained.

## Implementation

Fabric 1.16.5 and 1.21.1 inject at the return of `SoundSystem.getAdjustedPitch(SoundInstance)`. Forge 1.16.5 injects at the return of `SoundEngine.calculatePitch(ISound)`. The 26.4.1 target injects at the return of `SoundEngine.calculatePitch(SoundInstance)`. Only the pitch result is changed.

Each target is an independent Gradle build because the Java and Loom requirements differ across these Minecraft generations.

## Build

Run `gradle build` from the target directory with the matching Java toolchain. Java 8 is required for 1.16.5, Java 17 for Forge 1.20.1, Java 21 for 1.21.1, and Java 25 for 26.4.1. CI builds all configured targets independently. Forge 26.4.1 and NeoForge 26.4.1 are also included; the NeoForge 26.4.1 loader is currently beta.

## Remaining compatibility work

These are representative build targets, not proof of every intervening release. Intermediate versions still require per-version mapping and runtime validation. Forge 1.16.5 has been added as a separate Java 8 / ForgeGradle target. Forge and NeoForge 26.4.1 targets are also added; CI and in-game behavior validation are pending for these newest targets.
