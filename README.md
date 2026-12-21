<h1 align="center">GlissUI</h1>

<p align="center">
  <strong>Shared liquid glass design system for the Gliss suite.</strong><br>
  Reusable Jetpack Compose theme tokens, refractive optics, floating dock chrome, vector glyphs, and core screens for Android apps.
</p>

<p align="center">
  <a href="#components">Components</a> ·
  <a href="#usage">Usage</a> ·
  <a href="#development">Development</a> ·
  <a href="UNLICENSE">Unlicense</a>
</p>

## Components

| File | Purpose |
| --- | --- |
| `Theme.kt` | `GlissTheme`, `GlissNight` / `GlissDay` palettes, dynamic wallpaper theme, switchable `GlassAppearance` (`Liquid` / `Frosted`), Inter Variable typography, and `AppearancePreferences`. |
| `Glass.kt` | `GlassPill`, `GlassPanelShape`, `GlassMenu`, `GlassSurface`, `GlassClearSurface`, `GlassSegmentedTabs`, `GlassField`, `Atmosphere`, `TopScrollScrim`, `BottomDockScrim`, and `GlissRowCard`. |
| `Dock.kt` | `LiquidDock` floating capsule with drag-scrubbing lens droplet, velocity stretch, haptic detents, and matched-geometry Search orb takeover. |
| `Glyph.kt` | `Symbol` enum and `Glyph` Canvas vector icons shared across messaging and phone apps. |
| `Avatar.kt` | `AvatarCircle` with the 5-hue pastel gradient palette, initials fallback, and crisp contact photo rendering. |
| `Contacts.kt` | `ContactDirectoryEntry`, `ContactNames`, `ContactNumberMatches`, `rememberContactNames`, `readAvatar`, `dialablePhoneNumber`, `openContactEditor`, and `relativeTimeLabel`. |
| `ContactsDirectoryTab.kt` | Alphabetical contacts directory tab with optional per-row trailing action slot. |
| `SettingsTabLayout.kt` | Shared Settings layout (`Appearance`, `Contacts`, extensible app sections, and `About`) plus reusable card, radio, switch, and link rows. |
| `RolePromptScreen.kt` | Minimal default-role prompt screen shared by Glissend (SMS) and Glisscall (Dialer). |

## Usage

Consumer repositories in `~/Projects` resolve GlissUI automatically via Gradle composite build when checked out as a sibling folder `../glissui`, with `mavenLocal()` as a fallback:

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        google()
        mavenCentral()
        mavenLocal()
    }
}

val localGlissUi = providers.gradleProperty("glissuiDir").orNull?.let(::file)
    ?: providers.environmentVariable("GLISSUI_DIR").orNull?.let(::file)
    ?: file("../glissui")
if (localGlissUi.isDirectory) {
    includeBuild(localGlissUi) {
        dependencySubstitution {
            substitute(module("dev.gliss:glissui")).using(project(":glissui"))
        }
    }
}
```

```kotlin
// app/build.gradle.kts
dependencies {
    implementation("dev.gliss:glissui:0.1.0")
}
```

`glissui` declares zero Android permissions and zero manifest components. It bundles the Inter Variable typeface and exposes `androidx.compose.foundation`, `androidx.compose.material3`, and `dev.chrisbanes.haze:haze-glass:2.1.0` as API dependencies.

## Development

Requires Android SDK Platform 37.1, Build Tools 36.0.0, and JDK 17 (provided via the Nix flake on x86-64 Linux).

```sh
nix develop
./gradlew :glissui:assembleRelease :glissui:lintRelease :glissui:publishToMavenLocal
```

Consumers pick up edits immediately when built alongside `../glissui`. Run `publishToMavenLocal` whenever updating standalone checkouts that rely on `mavenLocal()`.

## Project links

- **Source Code**: [worktree.ca/charged/glissui](https://worktree.ca/charged/glissui)
- **Source Code (Mirror)**: [github.com/chargedcs/glissui](https://github.com/chargedcs/glissui)
- **Apps using GlissUI**: [Glissend](https://worktree.ca/charged/glissend) · [Glisscall](https://worktree.ca/charged/glisscall)

## Licence

GlissUI’s original code is dedicated to the public domain under the [Unlicense](UNLICENSE). Haze Glass 2.1.0 and the Gradle wrapper use the Apache License 2.0. The bundled Inter Variable font uses the SIL Open Font License.
