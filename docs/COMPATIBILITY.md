# Compatibility matrix

This document separates **loader ecosystem availability** from **this mod's verified build coverage**. A loader publishing builds for a Minecraft version does not mean this mod has been tested on that version.

## Minecraft / Java generation boundaries

| Minecraft generation | Typical Java runtime | Fabric | Forge | NeoForge |
|---|---:|---|---|---|
| 1.16.5 | 8 | Available | Available | Not available |
| 1.17.1 | 16 | Available | Available | Not available |
| 1.18–1.20.4 | 17 | Available | Available | Available from 1.20.2 |
| 1.20.5–1.21.x | 21 | Available | Available | Available |
| 26.x | 25 | Available | Availability is version-specific | Available |

Forge's Java generation boundaries and NeoForge's recommendation to use Forge on 1.20.1 / NeoForge from 1.20.2 onward are reflected in the selected build anchors. Always verify the exact Java and loader requirement for the chosen release.

## Configured build anchors

| Loader | Minecraft | Java | CI status |
|---|---:|---:|---|
| Fabric | 1.16.5 | 8 | Passed |
| Forge | 1.16.5 | 8 | Passed |
| Fabric | 1.18.2 | 17 | Pending |
| Forge | 1.19.4 | 17 | Pending |
| Fabric | 1.20.1 | 17 | Pending |
| Forge | 1.20.1 | 17 | Passed |
| NeoForge | 1.20.4 | 17 | Pending |
| Fabric | 1.21.1 | 21 | Passed |
| Forge | 1.21.1 | 21 | Passed |
| NeoForge | 1.21.1 | 21 | Passed |
| Forge | 1.21.3 | 21 | Pending |
| Fabric | 26.4.1 | 25 | Passed |
| Forge | 26.4.1 | 25 | Passed |
| NeoForge | 26.4.1 | 25 | Passed |

The nine original targets passed Actions run [#96](https://github.com/nestaida4096/Sound-Pitch-Expansion/actions/runs/52211053441), including the retried NeoForge 1.21.1 job. Five intermediate build targets were added in the current change and remain pending until the new Actions run completes.

CI success means compilation and packaging only. It does not prove that pitch values outside the vanilla range are audible in-game.

## Remaining coverage gaps

The following areas are not yet represented by a dedicated build anchor:
- Fabric and Forge 1.17.1.
- Fabric 1.19.x and Forge 1.18.x.
- Forge / NeoForge versions other than the anchors above.
- Patch releases whose mappings or sound-engine method signatures differ from the selected anchor.

Do not infer compatibility for these gaps from adjacent targets. Add each target only after checking the exact loader artifact, Java / Gradle requirements, mapped pitch method, and Mixin remapping behavior. Require CI success and an in-game test before marking it supported.

## Runtime validation status

Runtime validation is pending for all 14 configured build anchors. Use [the in-game verification plan](IN_GAME_TEST_PLAN.md) to test both enabled and disabled configurations, including pitches below 0.5 and above 2.0. Do not mark a target runtime-verified until the result is recorded for that exact Minecraft + loader combination.

## Primary upstream references

- [Fabric developer versions](https://fabricmc.net/develop/)
- [Fabric API 1.18.2](https://modrinth.com/mod/fabric-api/version/0.77.0%2B1.18.2)
- [Fabric API 1.20.1](https://modrinth.com/mod/fabric-api/version/0.92.2%2B1.20.1)
- [Forge 1.19.4 downloads](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.19.4.html)
- [Forge 1.20.1 downloads](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.20.1.html)
- [Forge 1.21.3 downloads](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.21.3.html)
- [Forge Java requirements and development guidance](https://github.com/MinecraftForge/MinecraftForge)
- [NeoForge 1.20.4 SoundEngine Javadocs](https://lexxie.dev/neoforge/1.20.4/net/minecraft/client/sounds/SoundEngine.html)
- [NeoForge user guide](https://docs.neoforged.net/user/docs/)
- [NeoForge versioning](https://docs.neoforged.net/docs/gettingstarted/versioning/)
