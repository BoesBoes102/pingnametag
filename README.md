# Description

Puts a ping next to player nametags in-game. 
This mod makes it easy for players to see the network latency of other players on the server.



**Configurable through NeoForge's Mods screen**

# Requirements/Installation
1. **Install NeoForge**:
   - Download NeoForge from the [NeoForged website](https://neoforged.net/).
   - Install the NeoForge version matching Minecraft 26.1.

2. **Install Cloth Config API**:
   - Download the [NeoForge edition of Cloth Config API](https://modrinth.com/mod/cloth-config/versions?l=neoforge).
   - Place Cloth Config and Ping Nametags in your Minecraft `mods` folder.

# Configuration

The configuration can be edited in-game from NeoForge's **Mods** screen.

| Option                 | Type            | Default Value | Description                                                                                                        |
|----------------------- |-----------------|---------------|--------------------------------------------------------------------------------------------------------------------|
| `enabled`              | `boolean`       | `true`        | Whether ping nametags are enabled or not.                                                                          |
| `pingTextPosition`     | `Left \| Right` | `Right`       | The position of the ping text placed next to the name.                                                             |
| `pingTextFormatString` | `String`        | `"(%dms)"`    | The format string for ping text. Must include a `%d`, which will be replaced dynamically by the actual ping value. |

# Demo
![demo](https://cdn.modrinth.com/data/cached_images/a7e1f326ce4493234d5c30bba51e88491f8f8138.png)
![config](https://cdn.modrinth.com/data/cached_images/fb8a4843fb4aea0d174c4b54d7d139c6e5ed2101.png)
