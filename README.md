# Mo' Structures

![GitHub issues](https://img.shields.io/github/issues/frqnny/mostructures.svg)
![GitHub license](https://img.shields.io/github/license/frqnny/mostructures.svg)
[![](http://cf.way2muchnoise.eu/378266.svg)](https://www.curseforge.com/minecraft/mc-mods/mo-structures)
[![](http://cf.way2muchnoise.eu/versions/378266.svg)](https://www.curseforge.com/minecraft/mc-mods/mo-structures)

Discover exciting structures with fun mini-dungeons and integrated lore!

## Building for Minecraft 26.3

Use JDK 25 and the Gradle wrapper. Run `./gradlew build` with GitHub Packages credentials in the root `.env` file (`gpruser` and `gprkey`).

To use locally built OmegaConfig JARs from a sibling checkout, run
`./gradlew build "-PomegaConfigDir=../omega-config-architectury"`.
The common, Fabric and NeoForge JARs must match `omega_config_version` and be in each module's `build/libs` directory.

## Contributing

Just contact me beforehand and then make a pr!

## Setup

For setup instructions please see the [fabric wiki page](https://fabricmc.net/wiki/tutorial:setup) that relates to the
IDE that you are using.
