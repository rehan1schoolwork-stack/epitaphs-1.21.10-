# Epitaphs 1.21.10 port — work in progress

Target: Minecraft 1.21.10 / NeoForge 21.10.64  
Original: Epitaphs 2.2.0 for Minecraft 1.21.1 / NeoForge 21.1.248

## Source changes made

- Updated Minecraft to `1.21.10`, the Minecraft dependency range to `[1.21.10]`, and NeoForge to `21.10.64`.
- Updated ModDevGradle to `2.0.149` and retained the project's Gradle 9.2.1 wrapper.
- Migrated CompoundTag/ListTag reads to the post-1.21.5 fallback APIs (`getIntOr`, `getStringOr`, `getCompoundOrEmpty`, `getListOrEmpty`, etc.).
- Added a UUID NBT helper for the vanilla four-int UUID representation, replacing removed `CompoundTag#getUUID` calls.
- Migrated inventory handling away from removed `Inventory.armor` / `Inventory.offhand` lists to equipment-slot accessors.
- Moved grave-drop cleanup from `Block#onRemove` to `BlockEntity#preRemoveSideEffects`.
- Updated the `ServerLevel#mayInteract` mixin parameter from `Player` to `Entity`.
- Updated Accessories integration for the 1.21.10 Accessories API: use `Container` instead of the removed `ExpandedSimpleContainer`, and use `ItemStackWithSlot.CODEC` for the new accessory NBT item-list format.
- Recreated FTB Chunks' public `ftbchunks:interact_whitelist` tag key locally so the source no longer needs to compile against an unavailable 1.21.10 FTB Chunks artifact.
- Updated integration dependencies to Curios `13.0.0+1.21.10`, Accessories `1.4.3-beta+1.21.10`, and Tool Belt 1.21.10 file `7331623`.
- Kept Cosmetic Armor Reworked as compile-only against its last published NeoForge API for 1.21.5; no 1.21.10 build was found, so that optional integration is not confirmed at runtime on 1.21.10.
- Removed unused EMI and stale 1.21.1-only runtime dependencies from the development profile.

## Additional checks

- Confirmed the configured Tool Belt CurseForge file ID `7331623` is the NeoForge 1.21.10 release.
- Confirmed Curios `13.0.0+1.21.10` is published for NeoForge 1.21.9–1.21.10.
- Confirmed Accessories `1.4.3-beta+1.21.10` is published for NeoForge 1.21.10.
- Updated the GitHub Actions workflow to upload `build/libs/*.jar` as a downloadable artifact after a successful build.
- Static source scan found no remaining legacy `CompoundTag#getUUID` calls or removed vanilla `Inventory.armor` / `Inventory.offhand` accesses.

## Build and verification status

**Not compiled or game-tested.** The build was attempted with the included Gradle wrapper, but the environment cannot resolve `services.gradle.org` (`UnknownHostException`). Gradle and Minecraft/NeoForge dependencies therefore cannot be downloaded here. The source changes are a migration pass, not proof of binary or runtime compatibility. A second local attempt reproduced the same `UnknownHostException` for `services.gradle.org`; this environment has no DNS/network access to the Gradle distribution host.

Do not treat this workspace or any JAR produced from it as a verified compatible release until `compileJava`, resource processing, a full JAR build, and a launch/test on Minecraft 1.21.10 / NeoForge 21.10.64 succeed. Optional integrations also need in-game checks with their corresponding 1.21.10 mods.
