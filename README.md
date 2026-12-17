# RotP: The World (OVA) — 1.21.1 port

A NeoForge addon that brings the OVA design of The World to the 1.21.1 version of Ripples of the Past. The port targets the addon API in the current `RipplesOfThePast-NeoForge` artifact (`1.21.1-0.4.0.1b-261203-a`) rather than the legacy 1.16.5 action and renderer APIs.

## Compatibility

- Minecraft 1.21.1
- NeoForge 21.1.262 or newer in the 21.1 line
- Java 21
- Ripples of the Past (`jojo_ripples`), using the 1.21.1 RotP Maven repository configured in `build.gradle`

Build with:

```sh
./gradlew build
```

## Included

- The World (OVA) as a registered stand, selectable from a Stand Arrow.
- Supported native moves: punch, barrage, heavy punch, charged heavy punch, guard, and the native time stop / time resume pair.
- The ported OVA stand appearance, converted into the 1.21.1 stand-skin model format, plus OVA ability icons and stand sounds.
- The current Ripples of the Past The World idle/time-stop animation and its 1.21.1 skin-based time-stop post effects.

The guard and time-stop skill entries are marked incomplete in the skill tree, matching the current upstream API's development status.

## Deliberately not ported

The legacy addon includes bespoke kick barrage, smash and time-stop attacks, a Zoom move, a road roller/fuel-truck entity, custom renderer code, and 1.16.5 post-processing shaders. Those features depended on APIs that are not available in the current 1.21.1 addon surface, so this port does not recreate them. Native moves and skin resources are used only where the current Ripples API supports them.

## Controls

The basic moves use the current RotP controls: left-click for punch (hold for barrage), right-click for heavy punch (hold for charged heavy punch), and middle-click for guard. Time stop is on the special-ability hotbar; Control-click its slot to use time resume. Key mappings can be changed in Minecraft's Controls menu.
