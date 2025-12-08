# Pixel Heroes - A Midterms Adventure

Game platformer 2D bertema neon city yang dibuat dengan Java dan JavaFX. Petualangan pahlawan melawan Shadow Lord yang mencuri Crystal of Light!

## Cerita Game

Dunia Aetheria terancam kegelapan setelah Shadow Lord mencuri Crystal of Light dari menara suci. Sebagai pahlawan terpilih, Anda harus melewati Light Realm dan Shadow Realm untuk mengalahkan boss dan mendapatkan kembali kristal!

- **Level 1-4**: Light Realm - Area permulaan dengan platform dan musuh sederhana
- **Level 5**: Tower Guardian Boss - Boss pertama Prism Warden
- **Level 6-9**: Shadow Realm - Area lebih gelap dengan tantangan lebih berat
- **Level 10**: Final Boss - Pertarungan epik melawan Shadow Lord

## Fitur Game

- **10 Level Story Mode** dengan kesulitan meningkat + 2 boss battle
- **Login System & Database** - Simpan progress dengan MySQL atau file lokal
- **Character Shop** - Beli dan ganti skin karakter (4 pilihan karakter)
- **Leaderboard** - Top 10 pemain dengan skor tertinggi
- **Boss Battle System** - Boss dengan HP bar, serangan proyektil, dan weapon drops
- **Weapon System** - Hero weapon untuk melawan boss, boss weapon pickup
- **Sistem Koin Global** - Koin yang dikumpulkan tersimpan untuk membeli di shop
- **Audio Manager** - Musik latar dan efek suara (jump, coin, stomp, boss hit, level clear)
- **Story Narrative** - Cerita disetiap level dengan panel neon style
- **Enemy AI** - Musuh berpatroli dan bisa diinjak
- **Fisika Platformer** - Gravitasi realistis, double jump, collision detection
- **Health System** - 3 nyawa (heart), respawn di checkpoint
- **Visual Effects** - Particles, clouds, glow text, gradients

## Kontrol Game

- **ARROW LEFT/RIGHT** atau **A/D** - Bergerak kiri/kanan
- **SPACE** atau **UP/W** - Lompat
- **ENTER** - Mulai game / Lanjut cerita / Konfirmasi
- **ESC** - Kembali ke menu

## Cara Bermain

1. **Login/Buat Karakter** - Buat akun baru atau login dengan karakter yang sudah ada
2. **Hindari atau Kalahkan Musuh** - Lompat di atas musuh untuk menginjak mereka
3. **Kumpulkan Koin** - Koin tersimpan secara global untuk membeli di shop
4. **Lawan Boss** - Gunakan weapon pickup untuk menyerang boss (level 5 & 10)
5. **Capai Finish Line** - Garis hijau di akhir setiap level
6. **Jangan Jatuh** - Hindari jurang atau Anda akan respawn dengan kehilangan 1 heart
7. **Shop & Upgrade** - Gunakan koin untuk membeli karakter baru di Character Shop
8. **Cek Leaderboard** - Lihat ranking pemain terbaik

## Persyaratan

- **Java JDK 17+** (wajib)
- **JavaFX SDK 21** atau lebih baru
- **MySQL Server** (opsional, untuk database - jika tidak ada akan pakai file `playerdata.sav`)
- **MySQL Connector** `mysql-connector-j-9.5.0.jar` (sudah ada di folder `lib/`)
- **Maven** (opsional, untuk build otomatis)

## Setup Database (Opsional)

Untuk fitur login, leaderboard, dan penyimpanan multi-user:

1. Buat database MySQL bernama `pixel_heroes`
2. Jalankan script SQL:
```bash
mysql -u root -p pixel_heroes < database_setup_fixed.sql
```
3. Sesuaikan kredensial di `DatabaseManager.java` (host, port, username, password)
4. Jika MySQL tidak tersedia, game otomatis pakai mode file (`playerdata.sav`)

## Cara Menjalankan

### Opsi 1: Quick Start (Tercepat)

```bash
quick-start.bat
```

Script ini otomatis compile dan run. Pastikan `JAVAFX_PATH` di dalam file menunjuk ke JavaFX SDK Anda (default: `C:\javafx-sdk-21.0.9\lib`).

### Opsi 2: Build & Run Manual

1. **Compile:**
```bash
build.bat
```

2. **Run:**
```bash
run.bat
```

Kedua script sudah include modul `javafx.controls`, `javafx.graphics`, dan `javafx.media`.

### Opsi 3: Menggunakan Maven

```bash
mvn clean javafx:run
```

### Opsi 4: IDE (IntelliJ IDEA / Eclipse)

1. Import project ke IDE
2. Tambahkan JavaFX library (`javafx.controls`, `javafx.graphics`, `javafx.media`)
3. Tambahkan `lib/mysql-connector-j-9.5.0.jar` ke classpath
4. Run `Main.java`

### Download JavaFX SDK

Jika belum punya JavaFX SDK: https://openjfx.io/
- Download JavaFX 21 atau lebih baru
- Extract ke folder (contoh: `C:\javafx-sdk-21.0.9`)
- Set path di batch files atau IDE

## Setup Asset & Audio

Pastikan folder `assets/` berisi semua file yang dibutuhkan:

```
assets/
├── characters/     (player sprites: idle, walk, jump)
├── enemies/        (enemy sprites)
├── platforms/      (platform textures)
├── backgrounds/    (area backgrounds)
├── ui/             (buttons, panels)
├── effects/        (particles, effects)
├── items/          (coin, heart, weapons)
└── audio/          (backsound, sfx: jump, coin, stomp, boss_hit, level_clear)
```

## Struktur Project

```
projekbusung/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── game/
│                   └── mario/
│                       ├── Main.java               (Entry point)
│                       ├── MainMenuUI.java         (Menu utama)
│                       ├── GameController.java     (Game loop & logic)
│                       ├── Player.java             (Karakter pemain)
│                       ├── Enemy.java              (Musuh biasa)
│                       ├── BossEnemy.java          (Boss enemy)
│                       ├── Platform.java           (Platform & koin)
│                       ├── GameLevel.java          (Level management)
│                       ├── StoryManager.java       (Sistem cerita)
│                       ├── CharacterShop.java      (Shop UI)
│                       ├── DatabaseManager.java    (Database handler)
│                       ├── PlayerData.java         (Player data model)
│                       ├── AudioManager.java       (Audio system)
│                       ├── ImageManager.java       (Image loading)
│                       ├── HeroWeapon.java         (Senjata hero)
│                       ├── BossWeaponPickup.java   (Weapon pickup)
│                       ├── VisualEffects.java      (Effects & particles)
│                       ├── GameFonts.java          (Font manager)
│                       └── CustomButton.java       (UI button)
├── assets/                 (Gambar & audio)
├── lib/                    (MySQL connector JAR)
├── out/                    (Compiled classes)
├── database_setup_fixed.sql
├── pom.xml
├── build.bat
├── run.bat
├── quick-start.bat
└── README.md
```

## Tips Bermain

- **Level 1-4**: Latihan dasar, pelajari kontrol dan musuh
- **Level 5**: Boss pertama - tunggu weapon drop merah untuk menyerang
- **Level 6-9**: Shadow Realm - area lebih gelap, musuh lebih banyak
- **Level 10**: Final boss Shadow Lord - timing penting, kumpulkan weapon!
- **Boss Strategy**: Hindari proyektil, tunggu weapon pickup, serang saat ada kesempatan
- **Koin**: Tersimpan permanent - gunakan untuk shop!
- **Shop**: Beli karakter baru dengan kemampuan berbeda
- **Leaderboard**: Kumpulkan high score untuk ranking tertinggi

## Troubleshooting

- **Game tidak jalan**: Pastikan JavaFX SDK path sudah benar di batch files
- **Database error**: Cek MySQL berjalan, atau biarkan game pakai mode file
- **Gambar tidak muncul**: Periksa folder `assets/` lengkap
- **Audio tidak bunyi**: Cek file audio ada di `assets/audio/`
- **Lag**: Tutup aplikasi lain, pastikan Java versi 17+

## Kredit

Game ini dibuat sebagai project pembelajaran pemrograman game 2D dengan JavaFX.

**Technologies:**
- Java 17+
- JavaFX 21
- MySQL
- Maven

Selamat bermain! 🎮
