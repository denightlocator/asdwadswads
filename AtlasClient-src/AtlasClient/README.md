# Atlas Client

A **blue-themed client menu GUI** for **Minecraft 1.21.11 (Fabric)**, styled after the
reference click-GUI screenshot — with **all modules removed**. This is *not* a cheat
client: the sidebar, search bar and category panels are all there, but there are no
module toggles, no exploits, nothing game-play altering. It's a clean shell / menu
you can extend with your own (legit) features.

## Features

- **Right Shift** opens the menu in-game (rebindable in Controls → Atlas Client)
- Dark UI with **blue accents** (`#3B82F6` / `#60A5FA` on near-black)
- Left sidebar: Modules · Settings · Visuals · HUD · Profiles · Configs · About
- Top search bar (works as a text field; nothing to search yet — no modules!)
- Six category columns with headers, empty bodies ("No modules")
- Window buttons (close works, min/max are decorative)
- **Zero gameplay changes** — pure client-side GUI

## Dependencies

Exactly two, both required for what this mod actually uses:

| Dependency | Why |
|---|---|
| Fabric Loader ≥ 0.17 | mod loading |
| Fabric API | keybinding registration + client tick event |

Minecraft 1.21.11, Yarn mappings, Java 21.

## Building

```bash
# Requires JDK 21
gradle build
```

The remapped, ready-to-use jar is at `build/libs/atlas-client-1.0.0.jar`.

## Installing

Drop `atlas-client-1.0.0.jar` + [Fabric API](https://modrinth.com/mod/fabric-api)
(`0.141.6+1.21.11`) into your `mods` folder. Press **Right Shift** in-game.

## Source layout

```
src/main/java/com/atlasclient/
├── AtlasClient.java        # entrypoint: keybind (Right Shift) + tick hook
└── gui/
    ├── AtlasScreen.java    # the menu screen (layout + input)
    ├── Theme.java          # all colors
    └── UiKit.java          # drawing helpers (borders, icons, stripes)
src/main/resources/
├── fabric.mod.json
└── assets/atlasclient/lang/en_us.json
```
