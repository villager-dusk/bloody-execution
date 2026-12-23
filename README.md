# Bloody Execution

Epic Fight executions use a target indicator and custom render layers to show the result of an attack. Start with [ExecutableIndicator](forge-1.20.1/src/main/java/net/bili114514/client/gui/epicfight/ExecutableIndicator.java) in the Forge 1.19.2 and 1.20.1 source.

[CurseForge downloads](https://www.curseforge.com/minecraft/mc-mods/epicfight-bloody-execution) · [Source terms](LICENSE) · [Third-party notices](THIRD_PARTY.md)

**All Rights Reserved.** This is a public source snapshot. The project does not grant an open-source license.

## Install and build

1. Create a separate Forge profile for the chosen Minecraft version. Check the release file’s dependencies, add the matching JARs to `mods/` and launch the profile. Check the Mods screen before opening an existing save.
2. For source work, select the directory containing the matching build guide. Use JDK 17. The root targets 1.19.2. Use forge-1.20.1 for the newer port. Supply matching Epic Fight, BloodyBits and Impactful JARs in the selected libs directory.
3. From that directory run `.\gradlew.bat build` in PowerShell or `bash gradlew build` in a Unix shell. Check `build/libs/` after success. A clean build and equivalence to published files remain unverified.

**Build guides** · [Root](BUILDING.md) · [forge-1.20.1](forge-1.20.1/BUILDING.md)

## Source history and bug reports

Latest Java import · [2026-12-09 · f91640c](https://github.com/villager-dusk/bloody-execution/commit/f91640c7fc85d9558cbf908e4c536e0cdbb5701a). The CurseForge counter covers the project’s file history.

[Report a problem](https://github.com/villager-dusk/bloody-execution/issues) with exact Forge and mod versions, steps, expected behavior and a redacted log. Include the animation, target, weapon and whether the indicator appeared before the attack. Discuss proposed changes before sharing patches. Keep third-party JARs out of reports.

## 中文说明

项目源码采用 All Rights Reserved。第三方组件保留原有许可。

- [Forge 1.19.2](BUILDING.md)
- [Forge 1.1.0](forge-1.20.1/BUILDING.md)
