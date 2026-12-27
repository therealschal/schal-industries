# Schal Industries

A large-scale Fabric mod for **Minecraft 1.21.11**.

Schal Industries is designed as one connected company and world-economy mod. Its systems will work together instead of being split into separate mods.

## Planned systems

- **Company & jobs:** Schal Industries departments, NPC employees, contracts, wages and promotions.
- **Economy:** Schal Credits (SC), player accounts, transfers, shops and player-to-player trading.
- **Trading:** Players, NPCs and occasionally Schal Industries buy and sell goods. NPC trade continues in the background.
- **Property:** Register a player-built home and request a custom hangar built by Schal Industries.
- **Furniture & building:** Buy furniture, decorations and building supplies for player bases.
- **Spaceflight:** Player ships, hangars, orbital stations and transport services.
- **Space stations:** Build a custom station through the space program or commission a predefined design (prebuild). Both options are physically constructed.
- **Station access:** Owners can keep stations private or open them for visitors and trade.

## Development principles

- One mod, with clearly separated internal systems.
- Keep background simulation lightweight and persistent.
- Make multiplayer trading and permissions server-authoritative.
- Avoid unnecessary ticking and expensive world scans.
- Keep client-only rendering and screens separate from common game logic.

## Development status

**0.1.0 — Project foundation**

- [x] Fabric project structure
- [x] Main and client initializers
- [x] Minecraft 1.21.11 configuration
- [x] Java 21 configuration
- [x] GitHub Actions build workflow
- [ ] First successful CI build
- [ ] First registered in-game item

The systems above are the project roadmap; they are not implemented yet.

## Build

Requires Java 21 and Gradle 9.2.1.

```bash
gradle build
```

The remapped mod JAR is generated in `build/libs/`.

## Project

- Mod ID: `schal_industries`
- Package: `de.schal.industries`
- Minecraft: `1.21.11`
- Loader: Fabric
- License: All rights reserved (unless changed by the project owner)
