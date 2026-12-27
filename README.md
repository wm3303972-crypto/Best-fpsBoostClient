# FPS-BOOSTER — Fabric 1.21.11

Client-side starter project for Minecraft Java 1.21.11.

## Build automatically on GitHub

1. Create a new repository on GitHub.
2. Upload **all files and folders** from this project ZIP. Make sure `.github/workflows/build.yml` is included.
3. Commit the files to the `main` branch.
4. Open the repository's **Actions** tab.
5. Select **Build FPS-BOOSTER** and open the newest successful run.
6. Under **Artifacts**, download `FPS-BOOSTER-Fabric-1.21.11`.
7. Extract the downloaded artifact ZIP. The `.jar` inside is the mod file; put it in your Minecraft `mods` folder together with Fabric API.

The workflow runs automatically on pushes and pull requests to `main`/`master`. You can also start it manually from **Actions → Build FPS-BOOSTER → Run workflow**.

## Local build

Requirements: JDK 21 and Gradle 8.14+.

```bash
gradle --no-daemon clean build
```

The JAR is created in `build/libs/`.

## Controls
- **Right Shift**: open/close the FPS-BOOSTER menu.
- **F8**: hide/show the FPS-BOOSTER interface. When hidden, the menu is forcibly closed.
- Neither shortcut is registered as a Minecraft KeyMapping, so neither appears in the Controls screen.

## Current implementation status

This is a **starter GUI project**, not a finished FPS optimizer. Menu entries marked with `*` are placeholders. Real performance features need to be implemented and tested individually; some require compatible companion mods or may not improve FPS on every computer. The project has not been compiled or tested in Minecraft in this environment.

## Icon

`src/main/resources/assets/fpsbooster/icon.png`
