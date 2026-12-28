# Compatibility matrix

This document separates **loader ecosystem availability** from **this mod's verified build coverage**. A loader publishing builds for a Minecraft version does not mean this mod has been tested on that version.

## Minecraft / Java generation boundaries

| Minecraft generation | Typical Java runtime | Fabric | Forge | NeoForge |
|---|---:|---|---|---|
| 1.16.5 | 8 | Available | Available | Not available for this generation |
| 1.17.1 | 16 | Available | Available | Not available |
| 1.18–1.20.4 | 17 | Available | Available | Available from 1.20.2; 1.20.1 is not a recommended NeoForge target |
| 1.20.5–1.21.11 | 21 | Available | Available | Available |
| 26.1+ | 25 | Available | Available | Available |

The Java ranges follow the loader / Minecraft toolchain guidance; always use the exact Java requirement published for the selected game and loader release. Forge's official guidance specifies Java 8 through 1.16.5, Java 16 for 1.17.1, Java 17 for 1.18–1.20.4, Java 21 for 1.20.5–1.21.11, and Java 25 for 26.1+. NeoForge recommends Forge for Minecraft 1.20.1 and NeoForge for Minecraft 1.20.2 and newer.

## This repository's build anchors

The eight original build anchors passed GitHub Actions run [#57](https://github.com/nestaida4096/Sound-Pitch-Expansion/actions/runs/52201465375). Forge 1.21.1 has been added as a ninth build target; its CI result is pending.

| Loader | Minecraft | Java | Build status |
|---|---:|---:|---|
| Fabric | 1.16.5 | 8 | CI passed |
| Forge | 1.16.5 | 8 | CI passed |
| Fabric | 1.21.1 | 21 | CI passed |
| Forge | 1.20.1 | 17 | CI passed |\n| Forge | 1.21.1 | 21 | CI pending |
| NeoForge | 1.21.1 | 21 | CI passed |
| Fabric | 26.4.1 | 25 | CI passed |
| Forge | 26.4.1 | 25 | CI passed |
| NeoForge | 26.4.1 | 25 | CI passed |

CI results refer to compilation and packaging only. They are not in-game runtime tests and do not establish that pitch values outside the vanilla range are audible in each target.

## Gaps and planned coverage

The following generations are not yet represented by dedicated build targets in this repository:

- Fabric and Forge: 1.17.1, 1.18.x, 1.19.x, 1.20.x (except Forge 1.20.1), and 1.21.x (except 1.21.1).
- NeoForge: 1.20.2–1.20.4 and 1.21.x (except 1.21.1).
- All loaders: patch releases within an already represented Minecraft generation still need validation when mappings or sound-engine signatures change.

Do not infer compatibility for these gaps from adjacent targets. Add a target only after checking the exact loader artifact, Java / Gradle requirements, mapped sound-pitch method, and Mixin remapping behavior for that Minecraft release. Then require CI success and an in-game pitch test before marking it supported.

## Runtime validation status

Runtime validation is still pending for all eight build anchors. Use [the in-game verification plan](IN_GAME_TEST_PLAN.md) to test both enabled and disabled configurations, including pitches below 0.5 and above 2.0. Do not mark a target runtime-verified until the result is recorded for that exact Minecraft + loader combination.

## Primary upstream references

- [Minecraft 26.4.1 release](https://www.minecraft.net/en-us/article/minecraft-java-edition-26-4-1)
- [Fabric developer versions](https://fabricmc.net/develop/)
- [Fabric for Minecraft 26.4](https://www.fabricmc.net/2026/12/08/264.html)
- [Forge 1.16.5 downloads](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.16.5.html)
- [Forge 1.20.1 downloads](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.20.1.html)
- [Forge 26.4.1 downloads](https://files.minecraftforge.net/net/minecraftforge/forge/)
- [Forge Java requirements and development guidance](https://github.com/MinecraftForge/MinecraftForge)
- [NeoForge user guide](https://docs.neoforged.net/user/docs/)
- [NeoForge versioning](https://docs.neoforged.net/docs/gettingstarted/versioning/)
