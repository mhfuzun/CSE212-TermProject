# CSE212-TermProject
Portakal Graphic Engine Mini Demo

## Modules

- `portakal-mini`: reusable Portakal Mini framework jar.
- `the-game`: demo/game application that imports `portakal-mini`.

```bash
mvn clean package
mvn -pl the-game -am package
```

```bash
mvn -f the-game/pom.xml exec:java
```

To use the framework from another Maven project after installing it locally:

```xml
<dependency>
    <groupId>com.portakalmini</groupId>
    <artifactId>portakal-mini</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

```bash
mvn install
```


## Sprite Editor:
```bash
sudo apt update
sudo apt install gimp
```

```bash
gimp asset.png
```

## Güncel problemler
Genel tablo: proje PDF isterlerinin büyük kısmını karşılıyor. Benim değerlendirmemle yaklaşık **%80-85 tamam**. Oyun, GUI, menü, level’lar, tank/enemy/base akışı, power-up’ların çoğu, map editor, high scores ve sesler var. En belirgin açıklar: **CSV yerine JSON storage**, **Options menüsünün boş olması**, **Star power-up’ın “iki eşzamanlı mermi” kısmının eksik görünmesi**, ve bazı küçük davranış/uyumluluk riskleri.

**Karşılananlar**
- **GUI / window frame:** Karşılanıyor. Swing pencere oluşturuluyor: [Main.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/Main.java:25), [SwingWindowController.java](/home/tarator/github_repos/CSE212-TermProject/portakal-mini/src/main/java/com/PortakalMini/Window/SwingBackend/SwingWindowController.java:35).
- **Ana menü:** Karşılanıyor. `New Game`, `Construction`, `Options`, `High Scores`, `Help`, `About`, `Exit` var: [MenuManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/MenuScene/MenuManager.java:31).
- **New Game:** Karşılanıyor. 1 ve 2 oyuncu başlatma var: [MenuManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/MenuScene/MenuManager.java:99).
- **Pause button / GUI pause:** Karşılanıyor. Top bar burger ve Escape ile pause açılıyor: [GameTopBar.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameManager/GameTopBar.java:69), [GameManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameManager/GameManager.java:260).
- **En az 3 level:** Fazlasıyla karşılanıyor. 6 stage var: [MapData.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/MapData.java:9).
- **Farklı zorluklar:** Büyük ölçüde karşılanıyor. Harita düzenleri ve enemy tank tipleri stage’lere göre değişiyor: [MapData.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/MapData.java:53), [TankType.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Tank/TankType.java:10).
- **20 düşman:** Karşılanıyor. Stage enemy listeleri 20 tanktan oluşuyor ve sağ panelde 20 ikon var: [MapData.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/MapData.java:13), [CanvasManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/Canvas/CanvasManager.java:16).
- **Can göstergesi sağ panelde:** Karşılanıyor: [CanvasManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/Canvas/CanvasManager.java:54).
- **Enemy tanklar üstten spawn olur:** Karşılanıyor. Default enemy spawn row `1`: [MapData.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/MapData.java:369), [MapManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/MapManager.java:284).
- **Enemy base ve player hedefler:** Karşılanıyor. Enemy target seçimi bird/player arasında yapılıyor: [MapManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/MapManager.java:463).
- **Level clear koşulu:** Karşılanıyor. Enemy sayısı bitince stage clear: [MapManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/MapManager.java:521).
- **Base yok olunca oyun biter:** Karşılanıyor: [Bird.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/Bird.java:35).
- **Oyuncu canları bitince oyun biter:** Karşılanıyor: [MapManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/MapManager.java:361).
- **Brick/steel/water/grass türleri:** Karşılanıyor: [BlockType.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/BlockType.java:6).
- **Brick kırılır, steel özel kuralla kırılır:** Büyük ölçüde karşılanıyor. Bullet steel’i ancak tank steel kırabiliyorsa damage’liyor: [Bullet.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Objects/Bullet.java:106). Player üç yıldızdan sonra steel kırabiliyor: [PlayerTank.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Tank/PlayerTank.java:79).
- **Bush tankları gizler:** Muhtemelen karşılanıyor. Grass layer `3`, tank sprite layer `2`, yani grass üstte çizilir: [BlockType.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/BlockType.java:9), [Tank.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Tank/Tank.java:55).
- **Map Editor:** Karşılanıyor. Construction menüsü, tile cycle, save/load/play var: [ConstructorManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/Constructor/ConstructorManager.java:21), [ConstructorManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/Constructor/ConstructorManager.java:208).
- **High Scores listesi:** Karşılanıyor. En fazla 10 skor tutuluyor ve gösteriliyor: [GameStorage.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/Storage/GameStorage.java:12), [HighScoresManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/HighScoresScene/HighScoresManager.java:67).
- **Game end’de name/time/date/score kaydı:** Kısmen karşılanıyor. Game over’da isim alıp skor kaydediliyor: [GameManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameManager/GameManager.java:340), [ScoreData.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/Storage/ScoreData.java:5).
- **Help ve About:** Karşılanıyor. Help metni ve About dialog var: [MenuManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/MenuScene/MenuManager.java:142), [GameCfg.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameCfg.java:31).
- **Bonus sesler:** Karşılanıyor. Sound manager ve çeşitli efekt/power-up sesleri var: [SoundManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/SoundManager/SoundManager.java:11), [PlayerTank.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Tank/PlayerTank.java:125).

**Kısmen/Eksik**
- **CSV dosyası şartı:** Eksik. PDF “separate CSV file” diyor; mevcut sistem `data/gameSaves.json` kullanıyor: [Main.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/Main.java:58). Bu grading’de yakalanabilir. En kritik uyumluluk açığı bu.
- **Options menüsü:** Eksik/boş. Menüde var ama case boş: [MenuManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/MenuScene/MenuManager.java:135).
- **Star power-up tam davranışı:** Kısmen. Bir yıldız fire cooldown düşürüyor, üç yıldız steel kırdırıyor; ama PDF’deki “iki yıldızda iki eşzamanlı mermi” görünmüyor. Tek `tank.attack(...)` çağrısı var: [PlayerInputController.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Tank/PlayerInputController.java:83).
- **Power-up spawn/görünürlük:** Var, ama PDF’de tüm power-up’ların oyuncu deneyiminde açık olması beklenir. Kod random power-up yaratıyor: [MapManager.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/MapManager.java:249). Bu iyi, ama demo sırasında tüm power-up’ları göstermek zor olabilir.
- **Map editor zorluk ayarı:** Kısmen. Farklı terrain öğeleriyle harita yaratabiliyor; ama enemy count/type/speed gibi “difficulty” editörü yok. Custom map default enemy ayarlarını kullanıyor: [ConstructorMapConfiguration.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Map/ConstructorMapConfiguration.java:10).

**Riskli Noktalar**
- PDF “skorları kullanıcıların tutup ayrı CSV’ye yazmalı” dediği için JSON storage kesinlikle tartışmalı. Bunu CSV export/save ile düzeltmek iyi olur.
- High score kaydı şu anda game over’da yapılıyor; PDF “at the end of each game” dediği için bu mantıklı, ama stage clear sonrası result ekranı “end of level” gibi de görülebilir. Senin son tercihin run sonunda, yani kayıp ettiğinde yazmak.
- Enemy tanklar brick kırabiliyor; steel kırma enemy için sadece `ENEMY_STEEL_BREAKER` tipiyle mümkün. PDF steel’i oyuncu üç yıldızdan sonra kırar diyor, enemy steel kırmamalı gibi yorumlanırsa bu enemy tipi tartışmalı olabilir: [TankType.java](/home/tarator/github_repos/CSE212-TermProject/the-game/src/main/java/com/TheGame/GameScene/Tank/TankType.java:13).

**Öncelikli Düzeltme Önerisi**
1. High scores için JSON’a ek olarak CSV dosyası yaz: `name,time,date,score`.
2. Options menüsüne en azından basit bir ekran/dialog ekle veya menüden kaldırma riskini değerlendir.
3. Star level 2 için iki mermi/çift atış ekle.
4. Custom map editor’a enemy type/count gibi basit difficulty seçenekleri eklenirse PDF’deki “different difficulties” kısmı güçlenir.

Derleme kontrolü: `mvn -q test` geçti.