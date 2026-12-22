# GlissUI

GlissUI is the shared Jetpack Compose liquid-glass design system and backbone for **Glissuite** — a suite of fast, privacy-respecting FOSS Android apps with a unified liquid glass aesthetic (**Glissend**, **Glisscall**, **Glisscalc**, and future apps).

## Build and publish

Run inside the Nix development shell from the repository root:

```sh
nix develop
./gradlew :glissui:assembleRelease :glissui:lintRelease :glissui:publishToMavenLocal
```

## Invariants

- **Zero permissions and zero components.** `glissui/src/main/AndroidManifest.xml` must stay `<manifest />` so consumer apps keep exact manifest allowlists.
- **Single source of truth for visuals.** Theme tokens, Inter Variable font, Haze Glass 2.1.0 optics, floating dock physics, shared glyphs, contacts directory UI, and settings layout live here. The Glissuite / GlissUI logo assets live at `docs/media/glissuite-logo.png` and `docs/media/glissuite-logo.svg`.
- **Canadian English (`en-CA`).** Use Canadian English across prose, comments, UI copy, and commit messages unless an upstream API requires US spelling.
- **Brand and trademark neutrality.** Never reference proprietary third-party operating systems, platform brands, vendor design talks, proprietary UI frameworks, or proprietary system fonts in source code, identifiers, comments, documentation, commit messages, or release notes. Describe the design system purely in terms of Glissuite, GlissUI, and Android.
- **Git identity.** Work on `master`. Commit with both author and committer set to `Gemini <200291788+gemini-code-assist@users.noreply.github.com>` without modifying global Git config.
- **Licence.** Original code is dedicated to the public domain under the [Unlicense](UNLICENSE). Preserve third-party notices for Haze Glass 2.1.0 (Apache 2.0) and Inter Variable (SIL OFL).
