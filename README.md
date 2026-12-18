# Veil

**Privacy-first open-source WhatsApp companion for Android.**

## Download APK

The latest debug APK is built automatically by GitHub Actions.

1. Go to [Actions](https://github.com/harshpandita2000/veil/actions)
2. Click the latest **Build APK** run
3. Scroll down to **Artifacts**
4. Download `veil-debug-apk`
5. Install the `.apk` on your Android device (enable unknown sources if needed)

You can also trigger a new build manually from the Actions tab → **Build APK** → **Run workflow**.

## Features

- Jetpack Compose UI with Material 3
- Chats list → real chat detail with message bubbles
- Privacy controls (Ghost Mode, Hide Ticks, Hide Typing, Local History Vault)
- Account linking screen (QR flow skeleton)
- Session management
- Rust JNI bridge skeleton ready for whatsapp-rust

## Requirements

- Android Studio Ladybug+
- Android SDK 35
- JDK 17+
- (Optional) Rust + cargo-ndk for the protocol bridge

## Build & Run

```bash
git clone https://github.com/harshpandita2000/veil.git
cd veil
```

Open in Android Studio → Sync → Run.

### Building the Rust bridge (optional)

```bash
cd rustbridge
rustup target add aarch64-linux-android
cargo ndk -t arm64-v8a -o ../app/src/main/jniLibs build --release
```

## Architecture

- `app/` — Kotlin + Compose UI
- `rustbridge/` — Rust JNI wrapper around whatsapp-rust (skeleton)
- `SessionManager` + `WhatsAppBridge` — linking and protocol boundary

## Roadmap

- [x] UI shell + chat screen + privacy toggles
- [x] Linking screen + session skeleton
- [x] Rust bridge structure
- [ ] Real whatsapp-rust integration + QR generation
- [ ] Message send/receive + local history vault
- [ ] Media, calls, multi-account

## Disclaimer

Independent open-source project.  
**Not affiliated with WhatsApp or Meta.**  
Unofficial clients may violate WhatsApp Terms of Service. Use at your own risk.
