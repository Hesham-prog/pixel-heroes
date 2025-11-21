# 🎨 PANDUAN ASSETS & GAMBAR

## ⚡ PENTING: NAMA FILE BEBAS!
**Sistem sekarang AUTO-SCAN semua file PNG!**
- ✅ Nama file TIDAK harus sama persis dengan contoh
- ✅ System otomatis detect dan load
- ✅ Hanya 1 background untuk semua level

# 🎨 PANDUAN ASSETS & GAMBAR

## 📁 STRUKTUR FOLDER

```
projekbusung/
└── assets/
    ├── characters/       → Gambar karakter player
    ├── enemies/          → Gambar musuh
    ├── platforms/        → Gambar platform/tanah
    ├── backgrounds/      → Gambar background
    ├── ui/              → Gambar UI (button, panel, dll)
    ├── effects/         → Gambar efek visual
    └── items/           → Gambar item (coin, heart, dll)
```

---

## 🎯 GAMBAR YANG DIBUTUHKAN

### 📌 **PRIORITAS TINGGI** (Harus Ada)

#### 1. **CHARACTERS** (Karakter Player)
📁 Lokasi: `assets/characters/`

| File | Ukuran | Deskripsi |
|------|--------|-----------|
| `player_idle.png` | 40x50px | Player berdiri diam |
| `player_walk1.png` | 40x50px | Player jalan frame 1 |
| `player_walk2.png` | 40x50px | Player jalan frame 2 |
| `player_jump.png` | 40x50px | Player melompat |

💡 **Tips**: 
- Gunakan background transparan (PNG)
- Facing right (menghadap kanan)
- Pixel art atau cartoon style

---

#### 2. **ENEMIES** (Musuh)
📁 Lokasi: `assets/enemies/`

| File | Ukuran | Deskripsi |
|------|--------|-----------|
| `enemy_idle.png` | 40x40px | Musuh diam |
| `enemy_walk1.png` | 40x40px | Musuh jalan frame 1 |
| `enemy_walk2.png` | 40x40px | Musuh jalan frame 2 |

💡 **Tips**: 
- Background transparan
- Bisa berupa monster, zombie, atau apapun

---

#### 3. **PLATFORMS** (Platform/Tanah)
📁 Lokasi: `assets/platforms/`

| File | Ukuran | Deskripsi |
|------|--------|-----------|
| `platform_ground.png` | 50x50px | Tanah/ground (akan di-tile) |
| `platform_floating.png` | 50x20px | Platform melayang |
| `platform_brick.png` | 50x50px | (Optional) Brick/bata |

💡 **Tips**: 
- Gambar harus bisa di-tile (seamless)
- Gunakan texture yang jelas (grass, stone, brick, dll)

---

#### 4. **ITEMS** (Item Koleksi)
📁 Lokasi: `assets/items/`

| File | Ukuran | Deskripsi |
|------|--------|-----------|
| `coin.png` | 30x30px | Koin untuk dikumpulkan |
| `coin_shine.png` | 30x30px | (Optional) Koin berkilau |
| `heart.png` | 30x30px | (Optional) HP restore |
| `star.png` | 30x30px | (Optional) Power-up |

---

#### 5. **BACKGROUNDS** (Latar Belakang)
📁 Lokasi: `assets/backgrounds/`

| File | Ukuran | Deskripsi |
|------|--------|-----------|
| `area1_background.png` | 1200x700px | Background Area 1 (Light Realm) |
| `area2_background.png` | 1200x700px | Background Area 2 (Shadow Realm) |

💡 **Tips**: 
- Area 1: Bright, colorful (langit biru, awan, gunung)
- Area 2: Dark, spooky (langit gelap, bulan, kabut)

---

### 📌 **PRIORITAS SEDANG** (Opsional tapi Bagus)

#### 6. **UI ELEMENTS** (Elemen Antarmuka)
📁 Lokasi: `assets/ui/`

| File | Ukuran | Deskripsi |
|------|--------|-----------|
| `button_normal.png` | 300x60px | Button normal |
| `button_hover.png` | 300x60px | Button saat hover |
| `button_pressed.png` | 300x60px | Button saat ditekan |
| `panel.png` | Flexible | Panel untuk UI |
| `health_bar.png` | 200x30px | Health bar background |
| `health_fill.png` | 200x30px | Health bar fill |
| `coin_icon.png` | 32x32px | Icon koin di HUD |

---

#### 7. **EFFECTS** (Efek Visual)
📁 Lokasi: `assets/effects/`

| File | Ukuran | Deskripsi |
|------|--------|-----------|
| `spark.png` | 16x16px | Particle spark |
| `smoke.png` | 32x32px | Asap |
| `star.png` | 16x16px | Bintang kecil |
| `explosion.png` | 64x64px | Ledakan kecil |

---

## 🎨 REKOMENDASI STYLE

### **Option 1: Pixel Art** (Recommended)
- Mudah dibuat
- Performa bagus
- Cocok untuk platformer
- Tools: Aseprite, Piskel, Photoshop

### **Option 2: Cartoon/Vector**
- Colorful dan fun
- Bisa lebih detail
- Tools: Inkscape, Adobe Illustrator, Figma

### **Option 3: Hand-drawn**
- Unik dan personal
- Bisa scan dari kertas
- Edit di Photoshop/GIMP

---

## 📥 CARA MEMASUKKAN GAMBAR

### **Langkah 1**: Siapkan Gambar
- Download/buat gambar sesuai list di atas
- Format: **PNG** dengan background transparan
- Nama file harus **EXACT** sesuai daftar

### **Langkah 2**: Copy ke Folder yang Tepat
```
Contoh:
- player_idle.png      → Copy ke: assets/characters/
- enemy_idle.png       → Copy ke: assets/enemies/
- platform_ground.png  → Copy ke: assets/platforms/
- coin.png            → Copy ke: assets/items/
- area1_background.png → Copy ke: assets/backgrounds/
```

### **Langkah 3**: Test Game
- Jalankan `build.bat`
- Jalankan `run.bat`
- Game akan otomatis load gambar
- Jika gambar tidak ada, akan pakai fallback (shapes)

---

## 🔍 TROUBLESHOOTING

### ❌ Gambar tidak muncul?
1. **Cek nama file** - Harus exact match (case sensitive)
2. **Cek lokasi** - File di folder yang benar?
3. **Cek format** - Harus PNG
4. **Cek console** - Lihat pesan error saat game start

### ❌ Gambar terpotong?
- Cek ukuran gambar sesuai rekomendasi
- Pastikan tidak ada whitespace berlebih

### ❌ Gambar blur?
- Jangan resize dengan interpolation
- Gunakan "Nearest Neighbor" untuk pixel art

---

## 🎁 RESOURCE GRATIS

### **Tempat Download Asset Gratis:**
1. **OpenGameArt.org** - Free game assets
2. **Itch.io** - Banyak asset gratis
3. **Kenney.nl** - Asset pack gratis high quality
4. **Craftpix.net** - Free & premium assets
5. **GameDev Market** - Beberapa gratis

### **Tools untuk Membuat Asset:**
1. **Aseprite** - Pixel art editor (bayar, tapi worth it)
2. **Piskel** - Free online pixel art
3. **GIMP** - Free Photoshop alternative
4. **Paint.NET** - Simple image editor
5. **Krita** - Free digital painting

---

## 📝 CHECKLIST

Gunakan checklist ini untuk track progress:

### Must Have (Minimal):
- [ ] player_idle.png
- [ ] enemy_idle.png
- [ ] platform_ground.png
- [ ] coin.png
- [ ] area1_background.png
- [ ] area2_background.png

### Nice to Have:
- [ ] Player animation (walk, jump)
- [ ] Enemy animation
- [ ] UI elements (buttons, panels)
- [ ] Effects (particles, explosions)

### Advanced:
- [ ] Multiple character skins
- [ ] Level-specific themes
- [ ] Animated backgrounds
- [ ] Weather effects

---

## 🚀 SETELAH GAMBAR SIAP

Setelah Anda memasukkan gambar ke folder `assets/`, beritahu saya dan saya akan:

1. ✅ Update kode untuk menggunakan gambar
2. ✅ Buat animasi untuk karakter
3. ✅ Implement parallax background
4. ✅ Polish visual effects
5. ✅ Optimize performa

---

## 💡 TIPS PRO

1. **Start Simple**: Mulai dengan gambar basic dulu
2. **Consistent Style**: Gunakan style yang sama untuk semua asset
3. **Test Frequently**: Test setiap kali tambah gambar baru
4. **Backup**: Simpan copy gambar di tempat lain
5. **Document**: Catat source/creator gambar untuk credit

---

**Siap mulai? Upload gambar Anda ke folder yang sesuai!** 🎨🚀

Kalau ada pertanyaan atau butuh bantuan, langsung tanya aja!
