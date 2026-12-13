# Malzeme İadesi (Fabric, Minecraft 26.4)

## .jar dosyasını oluşturma
**Kurulumsuz (GitHub):** Yeni bir repo aç, bu klasörün İÇİNDEKİLERİ (.github dahil) yükle,
Actions sekmesinde "build" bitince `mod-jar` dosyasını indir.

**Bilgisayarda:** Java 25 ve Gradle 9.8.0 kur, klasörde `gradle build` çalıştır.
Jar `build/libs/` içinde oluşur.

## Kurulum
Fabric Loader kur, jar'ı `mods` klasörüne at. Fabric API gerekmez.
Çok oyunculuda sunucuya kurulması yeterli.

## Varsayılanlar
Kazma 2, balta 2, kılıç 1, çapa 1, kürek ve mızrak %50 ihtimalle 1.
Netherite aletler elmas verir.

## Ayarlar: config/malzemeiadesi.json (değişince oyunu yeniden başlat)
Etikete girmeyen veya tamir malzemesi olmayan mod aleti için:

    "itemOverrides": {
      "modadi:dev_cekic": { "material": "modadi:yakut", "amount": 3 }
    }
