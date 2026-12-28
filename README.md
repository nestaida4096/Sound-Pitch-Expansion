# Sound Pitch Expansion

Client-side Minecraft mod that replaces the vanilla sound pitch clamp with the pitch requested by the sound instance.

## Compatibility target

The project targets Minecraft **1.16.5 through the latest stable release**. Loader availability differs by Minecraft generation; this does not imply that every intermediate version has a dedicated build yet.

| Build target | Loader | Minecraft | Java | CI state |
|---|---|---:|---:|---|
| `fabric-legacy` | Fabric | 1.16.5 | 8 | Passed |
| `forge-1.16.5` | Forge | 1.16.5 | 8 | Passed |
| `fabric-modern` | Fabric | 1.21.1 | 21 | Passed |
| `fabric-26` | Fabric | 26.4.1 | 25 | Passed |
| `forge-1.20.1` | Forge | 1.20.1 | 17 | Passed |
| `forge-1.21.1` | Forge | 1.21.1 | 21 | CI pending |
| `neoforge-1.21.1` | NeoForge | 1.21.1 | 21 | Passed |
| `forge-26.4.1` | Forge | 26.4.1 | 25 | Passed |
| `neoforge-26.4.1` | NeoForge | 26.4.1 | 25 | Passed |

All eight targets passed GitHub Actions run [#57](https://github.com/nestaida4096/Sound-Pitch-Expansion/actions/runs/52201465375). These are build/package checks, not in-game runtime validation. See [Compatibility](docs/COMPATIBILITY.md) for loader availability, Java generations, tested anchors, and unverified gaps.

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

Fabric 1.16.5 and 1.21.1 inject at the return of `SoundSystem.getAdjustedPitch(SoundInstance)`. Forge 1.16.5 injects at the return of `SoundEngine.calculatePitch(ISound)`. The 26.4.1 targets inject at the return of `SoundEngine.calculatePitch(SoundInstance)`. Only the pitch result is changed.

Each target is an independent Gradle build because the Java and Loom / ForgeGradle / ModDevGradle requirements differ across Minecraft generations.

## Build

Run `gradle build` from the target directory with the matching Java toolchain. Java 8 is required for 1.16.5, Java 17 for 1.18–1.20.4, Java 21 for 1.20.5–1.21.11, and Java 25 for 26.1+. CI builds the configured representative targets independently.

## Scope and limitations

The target list is a set of representative compatibility anchors, not proof of compatibility with every intervening release. Mixin targets, mappings, loader APIs, and build plugins change between Minecraft generations. Intermediate versions require their own source/mapping adaptation, CI build, and runtime validation before being advertised as supported.

See [the in-game verification plan](docs/IN_GAME_TEST_PLAN.md) before declaring runtime support.
