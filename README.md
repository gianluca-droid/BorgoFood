# BorgoFood

BorgoFood e' un progetto Android nativo demo scritto in Kotlin con Jetpack Compose, Material 3, Navigation Compose e architettura Single Activity.

L'app usa solo dati mock locali: non include backend, login, database remoto, fotocamera reale o API esterne.

## Schermate

- Welcome
- Preferenze alimentari
- Borghi
- Ristoranti
- Dettaglio ristorante
- Scan menu demo

## Requisiti

- Android Studio
- JDK 17
- Android SDK con compile SDK 35

## Apertura in Android Studio

1. Apri Android Studio.
2. Seleziona `Open`.
3. Scegli questa cartella `BorgoFood`.
4. Attendi il sync Gradle.
5. Avvia l'app su emulatore o dispositivo.

## Build APK

Da Android Studio:

- `Build > Build Bundle(s) / APK(s) > Build APK(s)`

Da terminale:

```bash
./gradlew assembleDebug
```

Su Windows puoi usare:

```powershell
.\gradlew.bat assembleDebug
```

L'APK debug viene generato in:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Stack

- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- Single Activity
- Mock data in memoria
