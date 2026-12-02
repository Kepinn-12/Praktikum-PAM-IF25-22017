# API LaporKampus

Backend JSON lokal untuk endpoint laporan aplikasi. Backend dapat dijalankan dengan Python tanpa memasang dependensi tambahan.

## Menjalankan

Dari folder `LaporKampus/api`, jalankan:

```bash
python server.py
```

Server berjalan di port `3000`. `BASE_URL` Android Emulator menggunakan `http://10.0.2.2:3000` untuk mengakses server di komputer host. Biarkan terminal server tetap berjalan saat aplikasi digunakan.

Endpoint yang tersedia:

- `GET /laporan` - daftar laporan
- `GET /laporan/:id` - detail laporan
- `POST /laporan` - menambahkan laporan dengan body JSON `{"judul":"...","lokasi":"..."}`

Data awal ada di `db.json`; permintaan `POST` menambahkan data ke file tersebut.

Server Python ini hanya mendengarkan komputer lokal untuk akses emulator. Untuk memakai ponsel fisik, ubah alamat bind di `server.py` ke `0.0.0.0` dan `BASE_URL` di `shared/src/commonMain/kotlin/data/LaporanApi.kt` ke IP lokal komputer, misalnya `http://192.168.1.10:3000`.
