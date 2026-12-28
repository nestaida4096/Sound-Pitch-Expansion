# Sound Pitch Expansion

Client-side Minecraft mod that replaces the vanilla sound pitch clamp with the pitch requested by the sound instance.

## Compatibility targets

The project targets Minecraft **1.16.5 through the latest stable release**. Loader availability differs by Minecraft generation. The table below reports configured build anchors; CI pending does not mean supported yet.

| Build target | Loader | Minecraft | Java | CI state |
|---|---|---:|---:|---|
| `fabric-legacy` | Fabric | 1.16.5 | 8 | Passed |
| `forge-1.16.5` | Forge | 1.16.5 | 8 | Passed |
| `fabric-1.18.2` | Fabric | 1.18.2 | 17 | Pending |
| `forge-1.19.4` | Forge | 1.19.4 | 17 | Pending |
| `fabric-1.20.1` | Fabric | 1.20.1 | 17 | Pending |
| `forge-1.20.1` | Forge | 1.20.1 | 17 | Passed |
| `neoforge-1.20.4` | NeoForge | 1.20.4 | 17 | Pending |
| `fabric-modern` | Fabric | 1.21.1 | 21 | Passed |
| `forge-1.21.1` | Forge | 1.21.1 | 21 | Passed |
| `neoforge-1.21.1` | NeoForge | 1.21.1 | 21 | Passed |
| `forge-1.21.3` | Forge | 1.21.3 | 21 | Pending |
| `fabric-26` | Fabric | 26.4.1 | 25 | Passed |
| `forge-26.4.1` | Forge | 26.4.1 | 25 | Passed |
| `neoforge-26.4.1` | NeoForge | 26.4.1 | 25 | Passed |

The nine pre-existing targets passed Actions run [#96](https://github.com/nestaida4096/Sound-Pitch-Expansion/actions/runs/52211053441), including the retried NeoForge 1.21.1 job. The five new intermediate targets are being built by the expanded CI matrix. Build/package success is not in-game runtime validation. See [Compatibility](docs/COMPATIBILITY.md).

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

The 1.16.5 and Fabric targets inject into the mapped sound-pitch calculation method for their game generation. Forge and NeoForge targets inject at the return of `SoundEngine.calculatePitch(SoundInstance)` (the 1.16.5 Forge target uses its legacy `ISound` signature). Only the pitch result is changed.

Each target is an independent Gradle build because Java, mappings, and Loom / ForgeGradle / ModDevGradle requirements differ across Minecraft generations.

## Build

Run `gradle build --no-daemon` from the target directory with the matching Java toolchain:
- Java 8: Minecraft 1.16.5
- Java 17: Minecraft 1.18.2–1.20.4
- Java 21: Minecraft 1.20.5–1.21.x
- Java 25: Minecraft 26.x

CI builds each configured representative target independently and uploads a JAR artifact for successful jobs.

## Scope and limitations

These are representative compatibility anchors, not proof of compatibility with every intervening release. Mixin targets, mappings, loader APIs, and build plugins can change between patch releases. A target is not considered supported until its CI build passes and the in-game test plan is completed for that exact Minecraft + loader combination.

See [the in-game verification plan](docs/IN_GAME_TEST_PLAN.md) before declaring runtime support.
