NAZIM BOT AI — Android başlanğıc layihəsi

Bu, Android Studio ilə açıla bilən ilkin tətbiq mənbə layihəsidir.
Hazır APK deyil.

Daxil olan funksiyalar:
- Azərbaycan dili üçün Android Text-to-Speech
- İstifadəçinin yazdığı mətni səsləndirmə
- Hazır salamlaşma elanı
- Hazır otaq qaydası elanı
- Səsi dayandırma

Vacib məhdudiyyətlər:
- Tətbiq WePlay-a qoşulmur.
- WePlay mesajlarını oxumur və otaqda avtomatik danışmır.
- Kişi səsinin mövcudluğu Android cihazında quraşdırılmış TTS mühərriki və səs paketindən asılıdır.
- WePlay inteqrasiyası yalnız platformanın icazə verdiyi API/SDK və qaydalar çərçivəsində ayrıca hazırlanmalıdır.

APK yaratmaq:
1. Android Studio quraşdırın.
2. Bu ZIP-i çıxarın.
3. Android Studio-da "Open" seçib NazimBotAI qovluğunu açın.
4. Gradle sinxronizasiyasının bitməsini gözləyin.
5. Build > Build Bundle(s) / APK(s) > Build APK(s) seçin.
6. APK adətən app/build/outputs/apk/debug/app-debug.apk yolunda yaranır.

Qeyd: İlk build üçün internet bağlantısı və uyğun Android SDK/Gradle komponentləri tələb oluna bilər.
