# In-game verification plan

This plan is the acceptance procedure for runtime compatibility. A successful Gradle build alone is not a runtime pass.

## Test environment record

For every tested combination, record:

- Minecraft version
- Loader name and exact version
- Java runtime version
- Mod JAR filename and SHA-256
- Other installed mods (or confirm a clean profile)
- Whether the game reached the title screen without Mixin or mod-loading errors

## Test cases

Use a controlled test sound whose sound instance returns a fixed pitch. A small temporary test mod or a test-only sound event may be used; do not rely on a sound whose pitch is randomized by vanilla gameplay logic.

| Case | Config | Requested pitch | Expected result |
|---|---|---:|---|
| Vanilla lower boundary | disabled | 0.5 | Vanilla behavior |
| Vanilla nominal pitch | disabled | 1.0 | Vanilla behavior |
| Vanilla upper boundary | disabled | 2.0 | Vanilla behavior |
| Below vanilla range | enabled | 0.25 | Requested pitch is used |
| Above vanilla range | enabled | 4.0 | Requested pitch is used |
| Inside vanilla range | enabled | 1.25 | Requested pitch is used |
| Invalid value | enabled | 0, negative, NaN, or infinity | Vanilla calculated result is retained |

The invalid-value cases should be exercised in a test harness, not by shipping malformed values in a production sound pack. The implementation must not pass zero, negative, NaN, or infinite pitch values to the sound engine.

## Procedure

1. Start the game once to create the config file.
2. Exit the game, set `enabled=true`, and restart.
3. Trigger the controlled sound at 0.25, 1.25, and 4.0. Confirm the below-range and above-range pitches are audibly distinct from their vanilla-clamped equivalents.
4. Set `enabled=false`, restart, and repeat. Confirm the vanilla calculation is retained.
5. Inspect the latest log for mod initialization errors, Mixin application errors, and config-load errors.
6. Repeat for every supported loader/version anchor. Do not extrapolate one loader's result to another.
7. Record the result in the compatibility matrix, including the exact game, loader, Java, JAR hash, and test outcome.

## Pass criteria

A target passes only when:

- The mod loads without Mixin application errors.
- The config is created and read at startup.
- Enabled mode audibly preserves pitches below 0.5 and above 2.0.
- Disabled mode preserves vanilla behavior.
- Invalid pitch inputs do not replace the vanilla result.
- No pitch-independent sound behavior is unintentionally changed.

If a test cannot be performed, mark it **not tested**, not passed.
