# CesarBox 🔐

A terminal-based Caesar Cipher application written in **Java**, built with **Gradle**, following **MVC** architecture.

## Project Structure

```
CesarBox/
├── build.gradle.kts                          # Kotlin DSL build file
├── settings.gradle.kts
├── README.md
└── src/main/java/com/cesarbox/
    ├── Main.java                             # Entry point
    ├── model/
    │   └── CipherEngine.java                # 🧠 Caesar cipher logic
    ├── view/
    │   └── TuiView.java                     # 🖥️ Terminal UI (ANSI colors)
    └── controller/
        └── AppController.java               # 🎮 App flow orchestrator
```

## How to Build & Run

### Prerequisites

- Java 17+ (`java --version`)
- Gradle 8+ (`gradle --version`)

### Build

```bash
gradle build
```

### Run

```bash
gradle run --console=plain
# or after build:
java -jar build/libs/CesarBox-1.0.0.jar
```

## Architecture (MVC)

| Layer | File | Role |
|---|---|---|
| **Model** | `CipherEngine.java` | Cipher logic, key normalization |
| **View** | `TuiView.java` | All I/O, ANSI colors, menus |
| **Controller** | `AppController.java` | Orchestrates flow, no logic/no print |

## Algorithm

```
encrypt(c) = (c - base + k) mod 26 + base
decrypt(c) = encrypt(c, 26 - k)
normalize(k) = ((k mod 26) + 26) mod 26
```

- Works for negative keys: `-1 → 25`
- Works for large keys: `299 → 13`
- Preserves spaces, digits, symbols
- Case-sensitive: `A-Z` and `a-z` shift independently

## Color Scheme

| Color | Meaning |
|---|---|
| 🟢 Green | Successful result |
| 🔴 Red | Error / invalid input |
| 🟡 Yellow | Menu & options |
| 🔵 Cyan | Prompts |
