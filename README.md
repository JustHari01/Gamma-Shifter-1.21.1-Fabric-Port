# Gamma Shifter (UNOFFICIAL)

A client-only port of [Gamma Shifter by Aaron McMicking](https://modrinth.com/mod/gamma-shifter), based on [1.0.4 for Minecraft 1.20.4](https://github.com/aaronmcmicking/gamma_shifter/tree/927f2b331311aef46869d9c6de374bbab3b3e32e). Distributed under MIT with the original copyright notice in LICENSE.

## Running

Install Fabric Loader 0.16.14 or later, Fabric API, Cloth Config 15.0.140 or later and Java 21 for Minecraft 1.21.1. Mod Menu is optional for the configuration screen. Check your server rules before using fullbright.

G toggles custom brightness. Use minus and equals to adjust it, left bracket for vanilla maximum, right bracket for full brightness and M to show the current value. Rebind keys under Controls. Settings are stored in config/gamma_shifter.properties.

This port updates HUD rendering, scopes extended slider validation to gamma and lets Auto Night respond to time skips in the Overworld. The client uses an original day/night icon. Shader packs may override brightness behavior.

## Building

Use Gradle 8.14.3 and JDK 21. Run gradle build and find the JAR in build/libs.

AI tools assisted with porting, testing, icon design and documentation.
