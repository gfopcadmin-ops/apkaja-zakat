# Kalkulator Zakat — APK Aja

**Zakat emas**: nisab 85 gram, kadar 2,5% (gram + nilai rupiah). — aplikasi Android offline buatan [APK Aja](https://apkaja.com/apk/kalkulator-zakat/). Tanpa iklan, tanpa pelacakan, tanpa izin apa pun.

## Fitur

- **Zakat emas**: nisab 85 gram, kadar 2,5% (gram + nilai rupiah).
- **Zakat harta/tabungan (maal)**: harta ≥ 85 g emas × harga emas → 2,5%.
- **Zakat penghasilan**: penghasilan bulanan ≥ (nisab emas ÷ 12) → 2,5% per bulan.
- **Zakat fitrah**: 2,5 kg beras × jumlah jiwa × harga beras per kg.
- Isian terakhir tersimpan otomatis; **tanpa iklan, tanpa izin, tanpa internet**.

## Patokan perhitungan

| Bagian | Patokan |
|---|---|
| Nisab emas | 85 gram emas |
| Kadar zakat emas & harta | 2,5% |
| Nisab penghasilan | (85 g × harga emas) ÷ 12 per bulan |
| Zakat fitrah | 2,5 kg beras (±3,5 liter) per jiwa |

Harga emas dan beras diisi manual mengikuti harga pasar. Aplikasi ini alat bantu hitung, bukan lembaga resmi (BAZNAS/LAZ).

## Unduh

APK resmi hanya dirilis lewat **GitHub Releases** repositori ini:

- [Rilis terbaru](../../releases/latest) — `apkaja-zakat-1.0.0.apk` + `.sha256`
- Halaman informasi & tautan: https://apkaja.com/apk/kalkulator-zakat/

Verifikasi file setelah diunduh:

```bash
sha256sum apkaja-zakat-1.0.0.apk
```

Bandingkan dengan isi `apkaja-zakat-1.0.0.apk.sha256` di halaman rilis.

## Kompatibilitas

| | |
|---|---|
| Paket | `com.apkaja.zakat` |
| Versi | 1.0.0 (versionCode 1) |
| Android minimal | 7.0 (API 24) |
| Target SDK | 35 (Android 15) |
| Lisensi | MIT |
| Izin | tidak ada |
| Ukuran APK | ±50 KB |

## Privasi

Semua data (isian terakhir) disimpan lokal memakai `SharedPreferences`. Aplikasi tidak memiliki izin internet dan tidak mengirim data ke mana pun.

## Struktur proyek

```
AndroidManifest.xml          manifest (tanpa izin)
app.json                     metadata build (versionCode/versionName/minSdk/targetSdk)
res/values/strings.xml       nama aplikasi
res/mipmap-*/ic_launcher.png ikon peluncur
src/com/apkaja/zakat/MainActivity.java
```

Aplikasi ini ditulis dengan **Java 8 murni + Android framework** (tanpa AndroidX, tanpa Gradle) agar mudah diaudit dan APK-nya kecil. UI disusun programatik di `MainActivity.java`.

## Cara build

Prasyarat: JDK 17, Android SDK build-tools 35.0.0 + platform `android-35`. Skrip yang dipakai APK Aja ada di `tools/build_apk.py` (aapt2 → javac → d8 → zipalign → apksigner):

```bash
python build_apk.py path/ke/proyek-ini
# hasil: dist/zakat-1.0.0.apk + dist/zakat-1.0.0.apk.sha256
```

APK publik ditandatangani dengan kunci rilis APK Aja (bukan kunci debug). Jika kamu build sendiri, tanda tangan akan berbeda sehingga harus uninstall dulu sebelum memasang build lain.

## English

**Zakat Calculator** — offline Android app for gold zakat (85 g nisab), wealth zakat, income zakat and fitrah, in Indonesian. No ads, no permissions, no internet. MIT.

## Lisensi

[MIT](LICENSE) © 2026 APK Aja (apkaja.com)
