**English** | [Türkçe](README.tr.md)

# CraftDistrict

**Bring everyday places to life in Minecraft!**

**[Download on CurseForge](https://www.curseforge.com/minecraft/mc-mods/craftdistrict)**

![Minecraft 1.20.1 and 1.21.1](https://img.shields.io/badge/Minecraft-1.20.1%20%7C%201.21.1-4d7b31?style=flat-square)
![Fabric](https://img.shields.io/badge/Loader-Fabric-dbd0b4?style=flat-square)
![Forge](https://img.shields.io/badge/Loader-Forge-34495e?style=flat-square)
![NeoForge](https://img.shields.io/badge/Loader-NeoForge-d3712c?style=flat-square)

[Collections](#decoration-collections) · [Compatibility](#supported-versions-and-dependencies) · [Installation](#installation) · [Development](#development)

## About CraftDistrict

CraftDistrict is a decoration-focused Minecraft mod featuring detailed furniture, equipment, interactive doors, customizable lighting, and everyday props. Build realistic shops, workplaces, public buildings, homes, entertainment venues, and industrial districts across 18 themed decoration collections.

**Version 2.2 — Factory Collection Update** introduces 29 new decorations, including a new Factory collection, a Hospital expansion with morgue and laboratory equipment, and an interactive doorbell.

## Features

- **Creative and Survival support** — Browse decorations in a dedicated Creative tab or craft them using the Assembly Station.
- **Interactive decorations** — Sit, recline, sleep on supported beds, open cabinets and lockers, operate doors, bounce on trampolines, and use interactive equipment.
- **Modular building** — Connect furniture, warehouse racks, ventilation ducts, LED panels, laboratory workbenches, bowling lanes, sports nets, conveyors, pipes, and safety fences.
- **Wrench customization** — Configure supported furniture colors, tablecloths, bedding, signs, room numbers, arcade themes, bowling balls, metal drums, pipe supports, and door settings.
- **Advanced lighting** — Six lighting effects, 16 dye colors, synchronized LED panels, and Manual, Redstone, or Proximity controls. Disco balls feature adjustable rotation and colored surface light projections.
- **Interactive doors** — Residential, sliding, garage, elevator, revolving, hidden, and modular roller shutter doors.
- **Access Control** — Customize Access Cards, register them with Badge Readers, and secure supported CraftDistrict and vanilla doors. Linked systems include ownership protection and Emergency Reset recovery.
- **Security checkpoints** — Functional rotating security turnstiles with modular barriers.
- **Performance-conscious design** — Optimized models, collision shapes, texture resources, and release JARs.
- **Nine languages** — Localized decoration names and supported interface text.

Most machines, appliances, vehicles, and display props are decorative. Supported interactions, lighting, and security mechanics add functionality to the buildings you create.

## Decoration collections

| Collection | Featured decorations |
|---|---|
| Bakery | Bread displays, pastry trays, ovens, mixers, and bakery furniture |
| Police Station | Investigation equipment, holding cells, armories, and security props |
| Fire Station | Firefighter gear, rescue equipment, hydrants, and dispatch furniture |
| Supermarket | Shelves, refrigerated displays, checkouts, shopping carts, and stock racks |
| Lighting | Lamps, streetlights, modular LED panels, chandeliers, and disco balls |
| Restaurant | Dining furniture, commercial kitchen equipment, service counters, and drive-thru equipment |
| Office | Workstations, conference tables, projectors, vending machines, and security systems |
| Hospital | Patient furniture, surgical and imaging equipment, morgue drawers, and laboratory decorations |
| Pharmacy | Medicine shelves, prescription stations, and pharmacy equipment |
| Hotel | Lobby furniture, guest rooms, elevators, spas, and poolside accessories |
| Bathroom | Showers, bathtubs, sinks, toilets, and restroom accessories |
| Casino | Slot machines, gaming tables, casino chips, and vaults |
| Doors | Residential, industrial, sliding, garage, elevator, revolving, and hidden doors, roller shutters, and doorbells |
| Bank | ATMs, teller counters, vault walls, modular glass partitions, and banking equipment |
| Sports | Gym equipment, modular sports nets, football goals, basketball hoops, archery, and golf equipment |
| Games | Arcade machines, board games, gaming consoles, gaming PCs, billiards, bowling equipment, and punch machines |
| School | Classroom furniture, lockers, educational posters, scientific models, and laboratory equipment |
| Factory | Modular conveyors, robotic arms, hydraulic presses, pipe systems, safety gates, forklifts, and maintenance equipment |

Open the **CraftDistrict** Creative tab to browse collections. General-purpose decorations appear in multiple relevant collections, and Survival & Crafting provides access to crafting materials and tools.

## Supported versions and dependencies

The following table lists the versions configured and tested in the project.

| Minecraft | Mod loader | Java | Required mod dependencies |
|---|---|---|---|
| 1.20.1 | Forge 47.4.26 | 17 | Architectury API 9.2.14 |
| 1.20.1 | Fabric Loader 0.19.3 | 17 | Architectury API 9.2.14 + Fabric API 0.92.11+1.20.1 |
| 1.21.1 | NeoForge 21.1.219 | 21 | Architectury API 13.0.8 |
| 1.21.1 | Fabric Loader 0.19.3 | 21 | Architectury API 13.0.8 + Fabric API 0.116.6+1.21.1 |

**Architectury API is required on every supported target. Fabric API is additionally required on Fabric.**

## Installation

1. Install a supported Minecraft version and its matching mod loader, using the Java version above.
2. Download the CraftDistrict release JAR for your exact Minecraft version and loader from [CurseForge](https://www.curseforge.com/minecraft/mc-mods/craftdistrict).
3. Place CraftDistrict and its required dependency JARs in the instance's `mods` folder. Install one CraftDistrict JAR per instance.
4. Launch Minecraft with the matching loader profile.

## Multiplayer and dedicated servers

CraftDistrict supports dedicated servers on all four supported targets. Server startup checks for version 2.2 passed on each target.

Install CraftDistrict and its required dependencies on both the server and joining clients, using compatible Minecraft, mod loader, and mod versions.

## Development

CraftDistrict is written in Java using official Mojang mappings, Architectury API, Architectury Loom, and Stonecutter. The Gradle wrapper pins Gradle 9.7.1.

### Repository structure

| Path | Purpose |
|---|---|
| [`src/main/java`](src/main/java) | Shared block, item, registry, networking, menu, rendering, and Mixin code |
| [`src/main/resources`](src/main/resources) | Models, textures, blockstates, localization, recipes, and loot tables |
| [`fabric/`](fabric), [`forge/`](forge), [`neoforge/`](neoforge) | Loader-specific integration and build configuration |
| [`versions/`](versions) | Minecraft-specific Java and dependency versions |
| [`build.gradle.kts`](build.gradle.kts) | Common build and resource processing |
| [`stonecutter.gradle.kts`](stonecutter.gradle.kts) | Multi-version build configuration and release JAR compression |
| [`gradle.properties`](gradle.properties) | Mod version and shared metadata |

Stonecutter processes version conditionals in shared source files and generates the sources for each target. Open the root directory as a Gradle project in your IDE.

### Build from source

Use JDK 21 to run Gradle and make the Java 17 and Java 21 toolchains available for the supported targets. The first Gradle sync resolves the Minecraft and mod dependencies.

To produce release JARs for all four targets:

```bash
./gradlew :fabric:1.20.1:remapJar :forge:1.20.1:remapJar :fabric:1.21.1:remapJar :neoforge:1.21.1:remapJar
```

On Windows PowerShell, use `.\gradlew.bat` in place of `./gradlew`.

The remapped release JARs are written to the following target-specific directories:

- `fabric/versions/1.20.1/build/libs/`
- `forge/versions/1.20.1/build/libs/`
- `fabric/versions/1.21.1/build/libs/`
- `neoforge/versions/1.21.1/build/libs/`

Release files use the naming scheme `craftdistrict-<loader>-<modVersion>+<minecraftVersion>.jar`.

### Development runs

Launch a development client or server using Gradle, for example:

```bash
./gradlew :fabric:1.21.1:runClient
./gradlew :forge:1.20.1:runServer
```

Select the loader and Minecraft version by changing the task path to one of the four supported targets.

### Implementation and performance

- Most decorative geometry uses baked models, cached voxel shapes, and blockstate-driven modular connections.
- Interactive features use server-side validation, Architectury networking, and persistent world data where required.
- Production resources use compact JSON, shared texture definitions, losslessly compressed PNGs, and optimized JAR compression.
- In version 2.2, isolated Minecraft model-loading tests measured approximately 2 MiB lower heap usage and all four release JARs became approximately 1.1% smaller. In-game FPS varies by setup.
- Version 2.2 validation included release builds, dedicated server startup, model and resource verification, and collision and interaction regression checks on both Minecraft versions.

## Supported languages

English (`en_us`), Turkish (`tr_tr`), Spanish (Spain, `es_es`), Portuguese (Brazil, `pt_br`), German (`de_de`), French (`fr_fr`), Russian (`ru_ru`), Simplified Chinese (`zh_cn`), and Japanese (`ja_jp`).

Minecraft's selected language determines the in-game localization.

## Bug reports

Use the repository's Issues section when available. Include the Minecraft, loader, CraftDistrict, and dependency versions, reproduction steps, affected blocks, and relevant logs or crash reports with private information removed.

## License

Copyright (c) 2026 Boran Mandacı

CraftDistrict's original source code, 3D models, textures, and other original project assets are distributed under the **MIT License (`MIT`)**, except where otherwise noted. See [LICENSE](LICENSE) for the complete license text. Third-party components retain their own licenses and notices.
