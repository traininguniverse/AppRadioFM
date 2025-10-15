# 📻 Radio FM - Aplikacja na Androida

![Android](https://img.shields.io/badge/Android-5.0%2B-green?logo=android)
![Java](https://img.shields.io/badge/Java-8-orange?logo=java)
![License](https://img.shields.io/badge/License-Open%20Source-blue)

Prosta i elegancka aplikacja na Androida do odtwarzania stacji radiowych FM przez streaming internetowy. Bez reklam, bez zbędnych uprawnień - tylko muzyka! 🎵

---

## 📻 Gdzie znaleźć stacje radiowe?

### **[fmstream.org](https://fmstream.org)** - Katalog streamów radiowych z całego świata!

Na tej stronie znajdziesz **setki stacji radiowych** z różnych krajów i gatunków muzycznych:
- 🇬🇧 BBC Radio (UK)
- 🇺🇸 NPR (USA) 
- 🇪🇸 RNE Radio 3 (Hiszpania)
- 🇦🇺 Triple R (Australia)
- 🇵🇱 Polskie stacje radiowe
- I wiele innych...

**Jak używać:** Wybierz stację → skopiuj URL strumienia → dodaj do aplikacji!

---

## ✨ Funkcje

- ✅ **Ręczne dodawanie stacji** - pełna kontrola nad swoją listą
- ✅ **Odtwarzanie w tle** - słuchaj nawet gdy aplikacja jest zminimalizowana
- ✅ **Powiadomienia** - informacje o odtwarzanej stacji
- ✅ **Trwały zapis** - stacje zapisywane lokalnie (SharedPreferences)
- ✅ **Usuwanie stacji** - z potwierdzeniem, aby uniknąć błędów
- ✅ **Material Design** - nowoczesny i intuicyjny interfejs
- ✅ **Brak reklam** - open source, całkowicie darmowa
- ✅ **Minimalne uprawnienia** - tylko Internet

---

## 📱 Wymagania

### Dla użytkowników:
- **Android 5.0 (Lollipop) lub nowszy** (API 21+)
- Połączenie z internetem (Wi-Fi lub dane mobilne)
- ~5-10 MB wolnej pamięci

### Dla deweloperów:
- **Android Studio** (Flamingo 2022.2.1 lub nowszy)
- **JDK 11** lub nowszy (projekt przetestowany z JDK 21)
- **Android SDK 33**
- **Gradle 8.5+**

---

## 🛠️ Technologia

### Stack technologiczny:

| Komponent | Technologia | Wersja |
|-----------|-------------|--------|
| **Język** | Java | 8 |
| **Min SDK** | Android 5.0 (Lollipop) | API 21 |
| **Target SDK** | Android 13 (Tiramisu) | API 33 |
| **Build System** | Gradle | 8.5 |

### Biblioteki:

```gradle
dependencies {
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.9.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.recyclerview:recyclerview:1.3.1'
    implementation 'androidx.coordinatorlayout:coordinatorlayout:1.2.0'
    implementation 'com.google.code.gson:gson:2.10.1'
}
```

### Komponenty Androida:
- **MediaPlayer** - odtwarzanie streamów audio
- **Service** - odtwarzanie w tle (RadioPlayerService)
- **Foreground Service** - powiadomienia podczas odtwarzania
- **RecyclerView** - lista stacji
- **SharedPreferences + Gson** - zapis/odczyt danych lokalnie

---

## 🚀 Instalacja

### Metoda 1: Instalacja APK na telefonie (dla użytkowników)

1. **Pobierz APK:**
   - Znajdź plik `app-debug.apk` w folderze `app/build/outputs/apk/debug/`
   - Lub zbuduj nowy APK (patrz poniżej)

2. **Prześlij na telefon:**
   - Przez kabel USB
   - Email / Cloud (Google Drive, Dropbox)
   - Bezpośrednio przez ADB: `adb install app-debug.apk`

3. **Zainstaluj:**
   - Otwórz plik APK na telefonie
   - Zezwól na instalację z nieznanych źródeł (Ustawienia → Bezpieczeństwo)
   - Kliknij "Instaluj"

### Metoda 2: Budowanie z kodu (dla deweloperów)

#### Krok 1: Sklonuj repozytorium
```bash
git clone https://github.com/traininguniverse/AppRadioFM.git
cd AppRadioFM
```

#### Krok 2: Otwórz w Android Studio
```
File → Open → wybierz folder AppRadioFM
```

#### Krok 3: Synchronizuj Gradle
- Android Studio automatycznie wykryje projekt
- Kliknij "Sync Now" gdy pojawi się banner
- Poczekaj na zakończenie synchronizacji (2-5 minut przy pierwszym razie)

#### Krok 4: Uruchom aplikację
**Opcja A: Na emulatorze**
1. Tools → Device Manager → Create Device (jeśli nie masz emulatora)
2. Wybierz urządzenie (np. Pixel 6) → Next
3. Wybierz system Android (np. API 33) → Download → Next → Finish
4. Kliknij zielony przycisk ▶ **Run**

**Opcja B: Na prawdziwym urządzeniu**
1. Włącz "Debugowanie USB" na telefonie:
   - Ustawienia → O telefonie → stuknij 7x w "Numer kompilacji"
   - Wróć → Opcje programisty → Debugowanie USB (włącz)
2. Podłącz telefon kablem USB
3. Zezwól na debugowanie na telefonie
4. Wybierz urządzenie z listy w Android Studio
5. Kliknij ▶ **Run**

#### Krok 5: Zbuduj APK (opcjonalnie)
```bash
# Przez terminal w Android Studio:
./gradlew assembleDebug

# APK będzie w:
# app/build/outputs/apk/debug/app-debug.apk
```

Lub w Android Studio:
```
Build → Build Bundle(s) / APK(s) → Build APK(s)
```

---

## 📖 Jak używać

### 1️⃣ Dodawanie stacji

1. Uruchom aplikację **Radio FM**
2. Naciśnij przycisk **+** (FloatingActionButton) w prawym dolnym rogu
3. Wprowadź **nazwę stacji** (np. "BBC Radio 1", "Radio ZET")
4. Wprowadź **URL strumienia** (np. `https://go-audio.toya.net.pl/63222`)
   - URL musi zaczynać się od `http://` lub `https://`
5. Naciśnij **"Zapisz stację"**
6. Stacja pojawi się na liście głównej

### 2️⃣ Odtwarzanie muzyki

1. Na liście stacji naciśnij przycisk **▶ Play** przy wybranej stacji
2. Aplikacja połączy się ze strumieniem (może potrwać 2-5 sekund)
3. Zobaczysz:
   - Banner na górze ekranu: "Teraz odtwarzane: [nazwa stacji]"
   - Powiadomienie systemowe z ikoną odtwarzacza
   - Czerwony przycisk **Stop** w lewym dolnym rogu
4. Muzyka odtwarza się **w tle** - możesz minimalizować aplikację lub używać innych aplikacji

### 3️⃣ Zatrzymywanie odtwarzania

- Naciśnij czerwony przycisk **⏸ Stop** w lewym dolnym rogu
- Lub zamknij powiadomienie przesuwając je w bok
- Lub wyłącz aplikację

### 4️⃣ Usuwanie stacji

1. Naciśnij przycisk **🗑️ Usuń** przy wybranej stacji
2. Potwierdź w oknie dialogowym: "Czy na pewno chcesz usunąć stację?"
3. Stacja zostanie permanentnie usunięta z listy

---

## 🎵 Przykładowe URL streamów

Gotowe do skopiowania! (Sprawdź aktualność na stronach stacji)

### 🇵🇱 Polskie stacje:
```
https://go-audio.toya.net.pl/63222
http://195.150.20.242:8000/rmf_fm
http://zet-net01.cdn.eurozet.pl:8400/
```

### 🌍 Międzynarodowe:
```
http://stream.live.vc.bbcmedia.co.uk/bbc_radio_one          # BBC Radio 1
http://stream.live.vc.bbcmedia.co.uk/bbc_world_service      # BBC World Service  
http://live-radio01.mediahubaustralia.com/2TJW/mp3/        # Triple R (Australia)
```

### 📡 Jak znaleźć więcej?
- **[fmstream.org](https://fmstream.org)** - największa baza streamów
- **[radio.garden](http://radio.garden)** - interaktywna mapa stacji
- Strony oficjalne stacji radiowych (często mają sekcję "Stream URL")

⚠️ **Uwaga:** URLe streamów mogą się zmieniać. Jeśli stacja nie działa, sprawdź oficjalną stronę.

---

## 📂 Struktura projektu

```
AppRadioFM/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/appradiofm/
│   │   │   ├── MainActivity.java              # 🏠 Ekran główny - lista stacji
│   │   │   ├── AddStationActivity.java        # ➕ Ekran dodawania stacji
│   │   │   ├── RadioStation.java              # 📻 Model danych stacji
│   │   │   ├── StationManager.java            # 💾 Zapis/odczyt z SharedPreferences
│   │   │   ├── StationAdapter.java            # 📋 Adapter dla RecyclerView
│   │   │   └── RadioPlayerService.java        # 🎵 Serwis odtwarzania w tle
│   │   │
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml          # Layout głównego ekranu
│   │   │   │   ├── activity_add_station.xml   # Layout formularza dodawania
│   │   │   │   └── station_item.xml           # Layout pojedynczej stacji
│   │   │   ├── values/
│   │   │   │   ├── strings.xml                # Teksty aplikacji (PL)
│   │   │   │   ├── colors.xml                 # Kolory Material Design
│   │   │   │   └── themes.xml                 # Motyw aplikacji
│   │   │   └── drawable/                      # Ikony i grafiki
│   │   │
│   │   └── AndroidManifest.xml                # ⚙️ Konfiguracja aplikacji
│   │
│   └── build.gradle                           # 🔧 Konfiguracja modułu
│
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties          # Wersja Gradle
├── build.gradle                               # 🔧 Konfiguracja projektu
├── settings.gradle                            # Ustawienia Gradle
├── .gitignore                                 # Ignorowane pliki w Git
└── README.md                                  # 📖 Ten plik

```

### 🏗️ Architektura

```
┌─────────────────┐
│  MainActivity   │  ← Ekran główny z listą stacji
└────────┬────────┘
         │
    ┌────▼─────────────────┐
    │  StationAdapter      │  ← RecyclerView adapter
    └──────────────────────┘
         │
    ┌────▼─────────────────┐
    │  RadioStation (model)│  ← Model danych
    └──────────────────────┘
         │
    ┌────▼─────────────────┐
    │  StationManager      │  ← Zapis/odczyt (Gson + SharedPreferences)
    └──────────────────────┘
    
    ┌──────────────────────┐
    │ RadioPlayerService   │  ← Odtwarzanie w tle (MediaPlayer)
    └──────────────────────┘
```

---

## 🐛 Rozwiązywanie problemów

### ❌ Stacja się nie odtwarza

**Możliwe przyczyny:**

1. **Brak internetu:**
   - Sprawdź połączenie Wi-Fi / dane mobilne
   - Spróbuj otworzyć przeglądarkę

2. **Nieprawidłowy URL:**
   - Upewnij się, że URL zaczyna się od `http://` lub `https://`
   - Sprawdź czy URL jest aktualny (na stronie stacji)
   - Spróbuj otworzyć URL w przeglądarce

3. **Stacja offline:**
   - Niektóre stacje mają przerwy techniczne
   - Spróbuj innej stacji

4. **Zablokowany cleartext traffic (Android 9+):**
   - Aplikacja ma `android:usesCleartextTraffic="true"` - powinno działać
   - Jeśli nie działa HTTP, użyj HTTPS

### ❌ Aplikacja się crashuje

**Rozwiązania:**

1. **Sprawdź wersję Androida:**
   - Wymagane minimum: Android 5.0 (API 21)
   - Sprawdź: Ustawienia → O telefonie → Wersja Androida

2. **Zobacz logi (dla deweloperów):**
   ```bash
   adb logcat | grep "AppRadioFM"
   ```

3. **Przeinstaluj aplikację:**
   - Odinstaluj starą wersję
   - Zainstaluj ponownie APK

### ❌ Nie mogę zainstalować APK

**"Pakiet wygląda na nieprawidłowy":**

1. **Zbuduj nowy APK:**
   ```
   Build → Clean Project
   Build → Build Bundle(s) / APK(s) → Build APK(s)
   ```

2. **Włącz instalację z nieznanych źródeł:**
   - Android 7-: Ustawienia → Bezpieczeństwo → Nieznane źródła ✓
   - Android 8+: Ustawienia → Aplikacje → Dostęp specjalny → Instaluj nieznane aplikacje → [twoja przeglądarka/pliki] → Zezwól

3. **Plik uszkodzony podczas transferu:**
   - Prześlij APK ponownie
   - Sprawdź rozmiar pliku (~5-6 MB)

### ❌ Gradle sync failed

**W Android Studio:**

1. **File → Invalidate Caches → Invalidate and Restart**
2. **Sprawdź wersję Gradle w `gradle-wrapper.properties`:**
   ```properties
   distributionUrl=https\://services.gradle.org/distributions/gradle-8.5-bin.zip
   ```
3. **Sprawdź wersję Android Gradle Plugin w `build.gradle`:**
   ```gradle
   classpath 'com.android.tools.build:gradle:8.2.2'
   ```

---

## 🤝 Współpraca (Contributing)

Chcesz pomóc w rozwoju? Świetnie! 

### Jak dodać nową funkcję:

1. **Fork** projektu
2. Stwórz branch: `git checkout -b feature/NowaFunkcja`
3. Commit zmian: `git commit -m 'Dodano NowaFunkcja'`
4. Push: `git push origin feature/NowaFunkcja`
5. Otwórz **Pull Request**

### Pomysły na funkcje:

- [ ] Eksport/import listy stacji (JSON)
- [ ] Kategoryzacja stacji (rock, pop, news, itp.)
- [ ] Ulubione stacje
- [ ] Equalizer
- [ ] Sleep timer (wyłączenie po czasie)
- [ ] Widget na ekran główny
- [ ] Wyszukiwanie stacji po nazwie
- [ ] Historia odtwarzanych stacji
- [ ] Wsparcie dla playlist (.m3u, .pls)

---

## 📝 FAQ (Często Zadawane Pytania)

**Q: Czy aplikacja jest darmowa?**  
A: Tak! Całkowicie darmowa i open-source, bez reklam.

**Q: Dlaczego aplikacja wymaga uprawnienia do Internetu?**  
A: Aby pobierać strumienie audio ze stacji radiowych.

**Q: Gdzie są przechowywane moje stacje?**  
A: Lokalnie na telefonie w SharedPreferences (`/data/data/com.example.appradiofm/shared_prefs/`).

**Q: Czy mogę słuchać radia offline?**  
A: Nie, aplikacja wymaga połączenia internetowego do strumieniowania.

**Q: Dlaczego niektóre stacje nie działają?**  
A: URLe streamów mogą się zmieniać lub stacje mogą być tymczasowo offline. Sprawdź oficjalną stronę stacji.

**Q: Czy aplikacja działa na tablecie?**  
A: Tak! Działa na każdym urządzeniu z Android 5.0+.

**Q: Jak dodać swoją stację radiową?**  
A: Musisz znać URL strumienia. Sprawdź stronę stacji lub [fmstream.org](https://fmstream.org).

---

## 📄 Licencja

Projekt open-source do użytku osobistego i edukacyjnego.

```
MIT License - możesz swobodnie używać, modyfikować i dystrybuować.
```

---

## 👨‍💻 Autor

**traininguniverse**

Aplikacja stworzona jako prosty, funkcjonalny odtwarzacz stacji radiowych FM.

---

## ⭐ Podziękowania

- **[fmstream.org](https://fmstream.org)** - za katalog stacji radiowych
- **Material Design** - za guidelines UI/UX
- **Android Community** - za wsparcie i dokumentację

---

<div align="center">

**📻 Ciesz się muzyką! 🎵**

Made with ❤️ for radio lovers

</div>

