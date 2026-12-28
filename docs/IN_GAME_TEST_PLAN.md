# In-game verification plan

A successful Gradle build alone is not a runtime pass.

## Test environment record

For every tested combination, record Minecraft version, loader and exact version, Java runtime, mod JAR SHA-256, other installed mods, startup result, and whether Mixin applied without errors.

## Configured build targets

Run the test matrix separately for each exact combination:

- Fabric 1.16.5
- Forge 1.16.5
- Fabric 1.18.2
- Forge 1.19.4
- Fabric 1.20.1
- Forge 1.20.1
- NeoForge 1.20.4
- Fabric 1.21.1
- Forge 1.21.1
- NeoForge 1.21.1
- Forge 1.21.3
- Fabric 26.4.1
- Forge 26.4.1
- NeoForge 26.4.1

## Test cases

Use a controlled test sound whose sound instance returns a fixed pitch. Do not rely on a sound whose pitch is randomized by gameplay logic.

| Case | Config | Requested pitch | Expected result |
|---|---|---:|---|
| Vanilla lower boundary | disabled | 0.5 | Vanilla behavior |
| Vanilla nominal pitch | disabled | 1.0 | Vanilla behavior |
| Vanilla upper boundary | disabled | 2.0 | Vanilla behavior |
| Below vanilla range | enabled | 0.25 | Requested pitch is used |
| Above vanilla range | enabled | 4.0 | Requested pitch is used |
| Inside vanilla range | enabled | 1.25 | Requested pitch is used |
| Invalid value | enabled | 0, negative, NaN, or infinity | Vanilla calculated result is retained |

Invalid-value cases should be exercised in a test harness. The implementation must not pass zero, negative, NaN, or infinite pitch values to the sound engine.

## Procedure

1. Start the game once to create the config file.
2. Exit the game, set `enabled=true`, and restart.
3. Trigger the controlled sound at 0.25, 1.25, and 4.0. Confirm the outside-range pitches are audible.
4. Set `enabled=false`, restart, and repeat. Confirm vanilla calculation is retained.
5. Inspect logs for mod initialization, Mixin application, and config-load errors.
6. Repeat for every configured loader/version target. Do not extrapolate one loader's result to another.
7. Record exact game, loader, Java, JAR hash, and outcome in the compatibility matrix.

## Pass criteria

A target passes only when the mod loads without Mixin errors, config is read at startup, enabled mode preserves below/above-range pitches, disabled mode preserves vanilla behavior, invalid inputs retain the vanilla result, and no non-pitch sound behavior changes.

If a test cannot be performed, mark it **not tested**, not passed.
