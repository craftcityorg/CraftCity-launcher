# CraftCity Client

Fork von TRS Launcher (https://github.com/craftcityorg/CraftCity-launcher).
Design, Startseite und Funktionen bleiben original TRS. Sichtbarer Name überall:
**CraftCity Client**. Nur die Lizenz-Attribution in About/Lizenz bleibt:
„Original TRS Launcher by Ohev Tamerin (theredstonee). …“ (siehe NOTICE, GPL-3.0
mit Zusatzterms 7(b)). Diese Attribution darf nicht entfernt werden.

## Stand / ehrlich
- PC (Windows/Linux): Tauri-Build im Repo vorhanden.
- Android: Tauri-Mobile + Spiel-Engine im Repo vorhanden (Amethyst/Pojav-Basis,
  siehe NOTICE). APK-Build über GitHub Actions möglich; signierte APK braucht
  eigenes Keystore-Secret, sonst unsigned APK (nicht normal installierbar).
- iOS: Engine + unsigned IPA im Repo vorhanden. IPA ist ohne Apple-Signing
  nicht direkt installierbar; AltStore/SideStore signieren mit eigener Apple-ID.
  JIT/Sideload-Limits bleiben.
- Local Account: UI-Komponente in diesem Patch (`app/components/LocalAccountLogin.vue`),
  Name lokal gespeichert, nur offline/Singleplayer. Kein Cracked-Online,
  keine Auth-Umgehung. Echte Launch-Integration muss noch an die
  Account-/Launch-Logik des Launchers angeschlossen werden (TODO).
- Identifier: `dev.theredstonee.trslauncher` bleibt vorerst, weil er tief in
  Android/iOS/Tests verdrahtet ist; sichtbarer Name ist CraftCity Client.
  Umbenennung nur mit vollständigem Mobile-/Test-Umbau (TODO).
- Updater: TRS-Update-Kanal darf für den Fork nicht benutzt werden.
  Im Patch ist der Updater zu deaktivieren bzw. auf eigenen Kanal zu legen.

## Build (Codespace / GitHub Actions)
Workflow: `.github/workflows/craftcity-build.yml` (nur manuell, nur Artefakte,
kein Release, kein Updater).
- Windows: `pnpm install --frozen-lockfile && pnpm tauri build`
- Linux: wie Windows, plus WebKitGTK-Systempakete, `--bundles appimage,deb,rpm`
- Android APK: Java 21, Android SDK/NDK, Rust-Target aarch64-linux-android,
  `pnpm tauri android build --apk --ci --target aarch64`
- iOS IPA (unsigned): macOS-Runner, `pnpm generate`,
  `bash scripts/ios-project.sh`, `bash scripts/ios-unsigned-ipa.sh release out/CraftCity-Client.ipa`

## Lizenz
GPL-3.0, Copyright Ohev Tamerin (Theredstonee) und Mitwirkende, plus
Attribution-Pflicht aus NOTICE. Quellcode des Forks offen lassen,
Änderungen kennzeichnen. Keine Minecraft-Dateien mitliefern.
