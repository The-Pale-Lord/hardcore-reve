# Hardcore Revive (Fabric, Minecraft 26.3)

Dying in a hardcore world: click **"Spectate World"** on the death screen and you
respawn in survival at your spawn point instead of becoming a spectator.
Your death statistics are erased (deaths, time since death, "killed by" counters,
last death location).

## Build
Requires JDK 25.

    ./gradlew build      # jar ends up in build/libs/
    ./gradlew runClient  # test in a dev client

If gradlew is missing, copy the gradle wrapper files from https://fabricmc.net/develop
(template generator) or run `gradle wrapper` with a local Gradle 9.x.

## Build without installing anything (GitHub Actions)
1. Create a free GitHub account and a new repository.
2. Upload this whole folder's contents to it (including the hidden `.github` folder).
3. Open the repo's **Actions** tab, pick "Build mod jar" and click **Run workflow**
   (it also runs automatically on every push).
4. When the run finishes, open it and download **hardcore-revive-jar** from the
   Artifacts section at the bottom. Unzip it to get the mod jar.
