# Bed Is Not Too Far Away (UNOFFICIAL)

A NeoForge 1.21.1 port of [Natte's Fabric mod](https://github.com/Natanaelel/BedIsNotTooFarAway/tree/2c4d007dc2d0a1a5d06ba1a318722ea32efb561a), licensed under MIT.

When you can interact with a bed, the server skips the additional distance check for sleeping. This does not extend your interaction reach. The port preserves the original mixin behavior and icon, updates the Minecraft method names and replaces Fabric metadata with NeoForge metadata.

## Installation

Use Java 21 and NeoForge 21.1.259 on Minecraft 1.21.1. Place the JAR in the mods folder of the server or singleplayer instance. Build from source with `./gradlew jar`.

## Alpha testing

At four blocks, the dedicated server rejected sleep with TOO_FAR_AWAY without the port. With the Alpha 1 JAR, the simulated player entered sleep at night on an unobstructed bed. Daytime returned NOT_POSSIBLE_NOW and a stone block above the bed returned OBSTRUCTED. This test called ServerPlayer.startSleepInBed directly. Client interaction and multiplayer connections have not been tested.

AI assisted with the NeoForge port, testing and documentation.
