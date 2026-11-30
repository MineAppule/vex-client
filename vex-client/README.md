# Vex Client (Fabric, Minecraft 1.21.4)

Features
- Custom main menu: Singleplayer / Multiplayer / Mods / Boost FPS / Options / Quit
- Mods screen (also opens in-game with Right Shift): FPS, CPS, Coordinates, Keystrokes, Toggle Sprint
- Boost FPS preset (applied automatically on first launch, re-run any time)
- Settings saved to config/vexclient.json

## Build
1. Install JDK 21 and Gradle 8.12+ (or copy the `gradle/` folder + `gradlew` from https://fabricmc.net/develop/template).
2. In this folder run: `gradle wrapper` (skip if you copied the wrapper)
3. Test in dev:  `./gradlew runClient`
4. Build jar:    `./gradlew build`  -> build/libs/vex-client-1.0.0.jar

## Install
Use the Fabric installer for 1.21.4, then put these in .minecraft/mods:
- vex-client-1.0.0.jar and Fabric API
- For much higher FPS: Sodium, Lithium, FerriteCore, EntityCulling, ImmediatelyFast (all on Modrinth)
