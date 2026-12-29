# Bed Is Not Too Far Away (UNOFFICIAL)

A NeoForge 1.21.1 port of [Natte's Fabric mod](https://github.com/Natanaelel/BedIsNotTooFarAway/tree/2c4d007dc2d0a1a5d06ba1a318722ea32efb561a), licensed under MIT.

When you can interact with a bed, the server skips the additional distance check for sleeping. This does not extend your interaction reach. The port preserves the original mixin behavior and icon, updates the Minecraft method names and replaces Fabric metadata with NeoForge metadata.

## Installation

Use Java 21 and NeoForge 21.1.259 on Minecraft 1.21.1. Place the JAR in the mods folder of the server or singleplayer instance. Build from source with `./gradlew jar`.

## Alpha testing

On a dedicated server, a simulated player passed the four-block distance check only with the port installed. The near check passed in both runs. A stone block above the bed position triggered the obstruction check in both runs. Client gameplay and multiplayer connections have not been tested.

AI assisted with the NeoForge port, testing and documentation.
