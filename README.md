# Moji Dots

Modern Android puzzle oyunu - Jetpack Compose ve Clean Architecture ile geliştirilmiş renkli nokta bağlama oyunu.

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green.svg" alt="Platform">
  <img src="https://img.shields.io/badge/Language-Kotlin-blue.svg" alt="Language">
  <img src="https://img.shields.io/badge/Architecture-Clean%20Architecture-orange.svg" alt="Architecture">
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-brightgreen.svg" alt="UI">
</p>

---

## Hakkında

MojiDots, aynı renkteki noktaları birleştirerek tahtadan temizlediğiniz bir bulmaca oyunudur. Oyun, ilerleyici zorluk sistemi, çoklu görsel temalar, özel nokta mekanikleri ve kalıcı seviye ilerleme takibi içerir.

### Temel Özellikler

- **50+ Benzersiz Seviye** - Her 5 seviyede yeni mekanikler eklenen ilerleyici zorluk
- **6 Premium Tema** - Space, ModSynth, Desert, Candy, Ocean ve Cyber temaları
- **Özel Nokta Mekanikleri** - Kilitli, sabitlenmiş, donmuş ve zincirli noktalar
- **İlerleme Kaydı** - Room veritabanı ile otomatik kayıt
- **Döngü Algılama** - Döngü oluşturarak aynı renkteki tüm noktaları temizleme
- **Akıllı Karıştırma** - Hamle kalmadığında otomatik algılama ve karıştırma önerisi
- **Yıldız Sistemi** - Performansa göre 1-3 yıldız kazanma
- **Animasyonlu Arayüz** - Akıcı animasyonlar, parçacık efektleri ve premium görsel

---

## Ekran Görüntüleri

<p align="center">
  <img src="screenshots/MojiDots_Preview.PNG" alt="MojiDots Preview" width="100%">
</p>

<p align="center">
  <img src="screenshots/MojiDots_Level1.png" alt="Level 1" width="30%">
  <img src="screenshots/MojiDots_Level2.png" alt="Level 2" width="30%">
  <img src="screenshots/MojiDots_Level3.png" alt="Level 3" width="30%">
</p>

<p align="center">
  <img src="screenshots/MojiDots_Level4.png" alt="Level 4" width="30%">
  <img src="screenshots/MojiDots_Level5.png" alt="Level 5" width="30%">
  <img src="screenshots/MojiDots_Level6.png" alt="Level 6" width="30%">
</p>

---

## Mimari

MojiDots, **Clean Architecture** prensiplerine uygun olarak üç katmanda geliştirilmiştir:

```
┌─────────────────────────────────────┐
│      PRESENTATION KATMANI           │
│   (UI, ViewModels, Compose)         │
└──────────────┬──────────────────────┘
               │ bağımlı
┌──────────────▼──────────────────────┐
│         DOMAIN KATMANI              │
│  (Use Cases, Models, Interfaces)    │
└──────────────┬──────────────────────┘
               │ bağımlı
┌──────────────▼──────────────────────┐
│          DATA KATMANI               │
│ (Repositories, Database, Logic)     │
└─────────────────────────────────────┘
```

### Proje Yapısı

```
com.example.mojidots/
├── core/
│   ├── data/local/          # Room database, DAOs, entities
│   ├── di/                  # Hilt dependency injection
│   ├── navigation/          # Navigation graph
│   └── ui/theme/            # Tema tanımları
│
└── feature/
    ├── game/
    │   ├── domain/          # Models, Use Cases, Interfaces
    │   ├── data/            # Repository implementations
    │   └── presentation/    # ViewModels, UI components
    │
    ├── level/
    │   ├── domain/          # Level models
    │   ├── data/            # Level generation
    │   └── presentation/    # Level selection UI
    │
    └── menu/
        └── presentation/    # Ana menü
```

### Design Patterns

- **MVVM** - UI ve iş mantığı ayrımı
- **Repository Pattern** - Veri kaynaklarının soyutlanması
- **Use Case Pattern** - Tek sorumluluk prensibi ile iş mantığı
- **Dependency Injection** - Hilt ile compile-time güvenli DI
- **Observer Pattern** - StateFlow ile reaktif UI güncellemeleri

---

## Oyun Mekanikleri

### Temel Oynanış

1. **Noktaları Bağla** - Aynı renkte 3+ bitişik nokta üzerinden yol çiz
2. **Tahtayı Temizle** - Hamle bitmeden seviye hedeflerini tamamla
3. **Döngü Oluştur** - Başlangıç noktasına geri bağlanarak o renkteki TÜM noktaları temizle
4. **Stratejik Planlama** - Özel noktaları ve sınırlı hamleleri akıllıca kullan

### Özel Nokta Türleri

| Tür | Açıklama |
|-----|----------|
| **Kilitli** | Etrafındaki noktalar temizlenene kadar seçilemez |
| **Sabitlenmiş** | Üstündeki noktalar temizlendiğinde yerinde kalır |
| **Donmuş** | Temizlenmek için birden fazla hamle gerektirir |
| **Zincirli** | Diğer noktalara bağlı, birlikte temizlenmeli |

### Seviye İlerlemesi

**Seviye 1-5: Öğretici**
- 6x6 ızgara, 3-4 renk
- 20-30 hamle
- Basit hedefler

**Seviye 6-10: Orta**
- Daha büyük ızgaralar (6x7, 7x7)
- 4 renk
- Azalan hamleler (21-25)

**Seviye 11-15: İleri**
- 7x7 ızgara + engeller
- 5 renk
- Stratejik engel yerleşimi

**Seviye 16-20: Uzman**
- Kilitli noktalar
- Daha yüksek hedefler
- Daha az hamle

**Seviye 21-25: Usta**
- Donmuş noktalar
- 6 renk
- Karmaşık desenler

**Seviye 26+: Ekstrem**
- Tüm mekaniklerin karışımı
- Değişken ızgara boyutları
- Maksimum zorluk

---

## Teknoloji Stack

### Temel Teknolojiler

- **Kotlin** - %100 Kotlin kod tabanı
- **Jetpack Compose** - Modern deklaratif UI
- **Coroutines & Flow** - Asenkron programlama ve reaktif akışlar
- **Hilt** - Dependency injection
- **Room** - Yerel veritabanı
- **Navigation Compose** - Tip güvenli navigasyon

### Mimari Bileşenler

- **ViewModel** - UI state yönetimi
- **StateFlow** - Reaktif state gözlemi
- **Use Cases** - İş mantığı kapsülleme
- **Repository Pattern** - Veri soyutlama katmanı

---

## UI/UX Özellikleri

### Animasyonlar

- **Nokta Nabzı** - Noktalarda hafif nefes alma efekti
- **Bağlantı Çizgileri** - Gradient ile akıcı yol çizimi
- **Patlama Animasyonu** - Temizlemede tatmin edici parçacık efekti
- **Yıldız Arkaplanı** - Menüde animasyonlu paralaks yıldızlar
- **Işıltı Efektleri** - İnteraktif elementlerde dinamik ışıma

### Görsel Geri Bildirim

- **Dokunsal Geri Bildirim** - Nokta bağlantısında titreşim
- **Skor Popup** - Hamlelerde animasyonlu skor gösterimi
- **İlerleme Çubuğu** - Görsel hedef tamamlama takibi
- **Kombo Sayacı** - Çoklu temizlemeler için seri takibi

### Responsive Tasarım

- **Uyarlanabilir Izgara** - Farklı ekran boyutlarına ölçeklenir
- **Dokunma Optimizasyonu** - Kolay oynanış için büyük dokunma alanları
- **Dikey Kilit** - Dikey oynanış için optimize edilmiş
- **Tam Ekran** - Sürükleyici kenardan kenara görüntü


---


---
---
---

# Moji Dots

A modern Android puzzle game built with Jetpack Compose and Clean Architecture - connect colorful dots and progress through challenging levels.

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green.svg" alt="Platform">
  <img src="https://img.shields.io/badge/Language-Kotlin-blue.svg" alt="Language">
  <img src="https://img.shields.io/badge/Architecture-Clean%20Architecture-orange.svg" alt="Architecture">
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-brightgreen.svg" alt="UI">
</p>

---

## About

MojiDots is a connect-the-dots puzzle game where players draw paths through matching colored dots to clear them from the board. The game features progressive difficulty, multiple visual themes, special dot mechanics, and persistent level progress tracking.

### Key Features

- **50+ Unique Levels** - Progressive difficulty with new mechanics every 5 levels
- **6 Premium Themes** - Space, ModSynth, Desert, Candy, Ocean, and Cyber themes
- **Special Dot Mechanics** - Locked, anchored, frozen, and chained dots
- **Progress Persistence** - Automatic save with Room database
- **Loop Detection** - Create loops to clear all dots of the same color
- **Smart Shuffle** - Automatic detection and shuffle when no moves available
- **Star Rating System** - Earn 1-3 stars based on performance
- **Animated UI** - Smooth animations, particle effects, and premium visuals

---

## Screenshots

<p align="center">
  <img src="screenshots/MojiDots_Preview.PNG" alt="MojiDots Preview" width="100%">
</p>

<p align="center">
  <img src="screenshots/MojiDots_Level1.png" alt="Level 1" width="30%">
  <img src="screenshots/MojiDots_Level2.png" alt="Level 2" width="30%">
  <img src="screenshots/MojiDots_Level3.png" alt="Level 3" width="30%">
</p>

<p align="center">
  <img src="screenshots/MojiDots_Level4.png" alt="Level 4" width="30%">
  <img src="screenshots/MojiDots_Level5.png" alt="Level 5" width="30%">
  <img src="screenshots/MojiDots_Level6.png" alt="Level 6" width="30%">
</p>

---

## Architecture

MojiDots follows **Clean Architecture** principles with three distinct layers:

```
┌─────────────────────────────────────┐
│      PRESENTATION LAYER             │
│   (UI, ViewModels, Compose)         │
└──────────────┬──────────────────────┘
               │ depends on
┌──────────────▼──────────────────────┐
│         DOMAIN LAYER                │
│  (Use Cases, Models, Interfaces)    │
└──────────────┬──────────────────────┘
               │ depends on
┌──────────────▼──────────────────────┐
│          DATA LAYER                 │
│ (Repositories, Database, Logic)     │
└─────────────────────────────────────┘
```

### Project Structure

```
com.example.mojidots/
├── core/
│   ├── data/local/          # Room database, DAOs, entities
│   ├── di/                  # Hilt dependency injection
│   ├── navigation/          # Navigation graph
│   └── ui/theme/            # Theme definitions
│
└── feature/
    ├── game/
    │   ├── domain/          # Models, Use Cases, Interfaces
    │   ├── data/            # Repository implementations
    │   └── presentation/    # ViewModels, UI components
    │
    ├── level/
    │   ├── domain/          # Level models
    │   ├── data/            # Level generation
    │   └── presentation/    # Level selection UI
    │
    └── menu/
        └── presentation/    # Main menu
```

### Design Patterns

- **MVVM** - Separation of UI and business logic
- **Repository Pattern** - Abstract data sources
- **Use Case Pattern** - Single-responsibility business logic
- **Dependency Injection** - Compile-time safe DI with Hilt
- **Observer Pattern** - Reactive UI updates with StateFlow

---

## Game Mechanics

### Core Gameplay

1. **Connect Dots** - Draw a path through 3+ adjacent dots of the same color
2. **Clear the Board** - Meet level goals before running out of moves
3. **Create Loops** - Connect back to start to clear ALL dots of that color
4. **Strategic Planning** - Use special dots and limited moves wisely

### Special Dot Types

| Type | Description |
|------|-------------|
| **Locked** | Cannot be selected until adjacent dots are cleared |
| **Anchored** | Stays in place when dots above are cleared |
| **Frozen** | Requires multiple clears to remove |
| **Chained** | Connected to other dots, must be cleared together |

### Level Progression

**Levels 1-5: Tutorial**
- 6x6 grid, 3-4 colors
- 20-30 moves
- Simple goals

**Levels 6-10: Intermediate**
- Larger grids (6x7, 7x7)
- 4 colors
- Reduced moves (21-25)

**Levels 11-15: Advanced**
- 7x7 grid with obstacles
- 5 colors
- Strategic obstacle placement

**Levels 16-20: Expert**
- Locked dots introduced
- Higher goals
- Fewer moves

**Levels 21-25: Master**
- Frozen dots
- All 6 colors
- Complex patterns

**Levels 26+: Extreme**
- Mix of all mechanics
- Variable grid sizes
- Maximum challenge

---

## Technical Stack

### Core Technologies

- **Kotlin** - 100% Kotlin codebase
- **Jetpack Compose** - Modern declarative UI
- **Coroutines & Flow** - Asynchronous programming and reactive streams
- **Hilt** - Dependency injection framework
- **Room** - Local database for progress persistence
- **Navigation Compose** - Type-safe navigation

### Architecture Components

- **ViewModel** - UI state management
- **StateFlow** - Reactive state observation
- **Use Cases** - Business logic encapsulation
- **Repository Pattern** - Data abstraction layer

---

## UI/UX Features

### Animations

- **Dot Pulsing** - Subtle breathing effect on dots
- **Connection Lines** - Smooth path drawing with gradient
- **Pop Animation** - Satisfying particle explosion on clear
- **Starfield Background** - Animated parallax stars on menu
- **Glow Effects** - Dynamic glowing on interactive elements

### Visual Feedback

- **Haptic Feedback** - Vibration on dot connection
- **Score Popup** - Animated score display on moves
- **Progress Bar** - Visual goal completion tracking
- **Combo Counter** - Streak tracking for multiple clears

### Responsive Design

- **Adaptive Grid** - Scales to different screen sizes
- **Touch Optimization** - Large touch targets for easy gameplay
- **Portrait Lock** - Optimized for vertical gameplay
- **Full Screen** - Immersive edge-to-edge display

---

## Project Stats

- **Lines of Code**: ~5,000+
- **Kotlin Files**: 50
- **Features**: 3 (Game, Level, Menu)
- **Use Cases**: 5
- **Themes**: 6
- **Levels**: 50+

---

