# RotP: The World (OVA) — Minecraft 1.21.1

NeoForge addon porting The World (OVA) to the current Ripples of the Past stand and skin APIs. The addon version is 1.1.0.

## Compatibility

- Minecraft 1.21.1
- NeoForge 21.1.262 or newer in the 21.1 line
- Java 21
- Ripples of the Past 1.21.1 API

Build with:

```sh
./gradlew build
```

## Included

- The World (OVA), available from a Stand Arrow.
- A four-step punch combo, barrage, heavy and charged punches, and finisher.
- RotP's native grab system: hold a living target and attack it with punches, barrage, or a heavy punch; an EXP-unlockable grab finisher adds a stronger follow-up.
- A Stand EXP skill tree for combo upgrades, finishers, grab, and time stop.
- OVA model, icons, sounds, time-stop effects, and animation clips for idle, combat actions, grab actions, summon, time stop, and time resume. The model skeleton is aligned to RotP's humanoid stand rig so those poses animate its bones.

The upstream guard and time-stop skills are marked WIP, matching their status in the current RotP API.

## Controls

- Left-click: punch combo; hold for barrage.
- Right-click: heavy punch; hold for charged heavy punch.
- Control + right-click: grab a target.
- While holding a target, use the regular punch, barrage, or heavy-punch controls to attack it. Press Q to release.
- Middle-click: guard.
- Time stop: hold its special-ability hotbar slot. Control-click that slot to resume time.

Key mappings can be changed in Minecraft's Controls menu.

## Deliberately not ported

The legacy addon includes bespoke kick barrage, smash and time-stop attacks, Zoom, a road-roller/fuel-truck entity, custom renderer code, and 1.16.5 post-processing shaders. Those features depend on APIs that are not available in the current 1.21.1 addon surface, so this port uses supported native RotP moves and skin resources instead.
