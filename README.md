# Sudoku - Nesne Yönelimli Programlama (OOP) Dönem Projesi

Java Swing kullanılarak geliştirilmiş, Nesne Yönelimli Programlama (OOP) ilkelerini ve temel tasarım kalıplarını uygulayan masaüstü Sudoku uygulaması.

## Özellikler
- **3 Zorluk Seviyesi:** Kolay, Orta ve Zor seviyelerinde anında yeni oyun başlatma.
- **Anlık Doğrulama ve Kilitleme:** Doğru girilen sayılar kilitlenir, yanlış girilen sayılar kırmızı ile vurgulanır.
- **3 Hata Hakkı:** Toplam 3 hatalı hamlede oyun sona erer ve sıfırlanır.
- **Geri Al (Undo):** Yapılan son yanlış hamleyi tek tıkla geri alma.
- **Görsel Vurgulama:** Seçili hücrenin bulunduğu satır, sütun ve 3x3'lük bölge otomatik olarak renklendirilir.

## Kullanılan OOP Kavramları
- **Abstraction (Soyutlama):** `Hucre` soyut sınıfı (`abstract class`) ve `Komut` arayüzü (`interface`).
- **Inheritance (Kalıtım):** `SabitHucre` ve `DuzenlenebilirHucre` sınıflarının `Hucre` sınıfından türetilmesi.
- **Polymorphism (Çok Biçimlilik):** `Hucre[][]` tahtası üzerinde `duzenlenebilirMi()` ve `degerAta()` metotlarının nesne tipine göre farklı davranması.
- **Encapsulation (Kapsülleme):** Sınıf değişkenlerinin `private` / `protected` tanımlanması ve getter/setter metotlarıyla kontrol edilmesi.
- **Method Overriding:** Alt sınıflarda `degerAta()`, `duzenlenebilirMi()` ve `toString()` metotlarının ezilmesi.
- **Method Overloading:** `OyunYoneticisi` içinde iki farklı parametreli `hamleYap()` metodunun tanımlanması.

## Kullanılan Tasarım Kalıpları (Design Patterns)
- **Singleton Pattern:** `OyunYoneticisi` sınıfının uygulama boyunca yalnızca tek bir örneğinin (`getInstance()`) bulunması.
- **Factory Pattern:** `TahtaFactory` sınıfının seçilen zorluk seviyesine göre `SabitHucre` ve `DuzenlenebilirHucre` nesnelerinden oluşan tahtayı üretmesi.
- **Command Pattern:** `Komut` arayüzü ve `HamleKomutu` sınıfı ile oyuncu hamlelerinin `Stack` yapısında tutulup geri alınabilmesi.

## UML Sınıf Diyagramı (Class Diagram)

```mermaid
classDiagram
    class Hucre {
        <<abstract>>
        -int satir
        -int sutun
        #int deger
        +getSatir() int
        +getSutun() int
        +getDeger() int
        +duzenlenebilirMi()* boolean
        +degerAta(int)* void
        +toString() String
    }

    class SabitHucre {
        +duzenlenebilirMi() boolean
        +degerAta(int) void
    }

    class DuzenlenebilirHucre {
        -boolean kilitli
        +kilitle() void
        +duzenlenebilirMi() boolean
        +degerAta(int) void
    }

    class Komut {
        <<interface>>
        +calistir() void
        +geriAl() void
    }

    class HamleKomutu {
        -Hucre hucre
        -int eskiDeger
        -int yeniDeger
        +calistir() void
        +geriAl() void
    }

    class TahtaFactory {
        +tahtaOlustur(String)$ Hucre[][]
        +cozumOlustur(String)$ int[][]
    }

    class OyunYoneticisi {
        -OyunYoneticisi instance$
        +int BOYUT$+int MAX_HATA$
        -Hucre[][] tahta
        -int[][] cozum
        -Stack~Komut~ hamleGecmisi
        -int hamleSayisi
        -int hataSayisi
        +getInstance()$ OyunYoneticisi
        +yeniOyun(String) void
        +hamleYap(int, int, int) boolean
        +hamleYap(int, int) boolean
        +geriAl() boolean
        +dogruMu(int, int) boolean
        +oyunBittiMi() boolean
        +kaybettiMi() boolean
    }

    class SudokuArayuz {
        -JButton[][] kutular
        -OyunYoneticisi yonetici
        -int seciliSatir
        -int seciliSutun
        +main(String[])$ void
    }

    Hucre <|-- SabitHucre
    Hucre <|-- DuzenlenebilirHucre
    Komut <|.. HamleKomutu
    HamleKomutu --> Hucre
    OyunYoneticisi --> Hucre
    OyunYoneticisi --> Komut
    OyunYoneticisi ..> TahtaFactory
    SudokuArayuz --> OyunYoneticisi
```

## Kurulum ve Çalıştırma
1. Projeyi bilgisayarınıza indirin veya klonlayın.
2. Tüm `.java` dosyalarının bulunduğu klasörde terminali açın ve derleyin:
   ```bash
   javac *.java
   ```
3. Uygulamayı başlatın:
   ```bash
   java SudokuArayuz
   ```
