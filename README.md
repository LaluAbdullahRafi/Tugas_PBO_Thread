# Tugas Thread & Database - Celenganku

Repositori ini berisi implementasi aplikasi **Celenganku** berbasis Java Swing yang terhubung ke database MySQL menggunakan JDBC serta menerapkan *background thread* agar antarmuka tetap responsif.

## Informasi Mahasiswa
- **NIM**: F1D02410012
- **Nama**: Lalu Abdullah Rafi Asyari

---

## Ringkasan Implementasi

1. **Database & Connector JAR**
   - Menggunakan database MySQL (`celenganku_db`) dengan tabel `tabungan`.
   - File `mysql-connector-j-*.jar` ditempatkan di folder proyek dan ditambahkan ke **Referenced Libraries** pada panel **JAVA PROJECTS** di VS Code.

2. **Operasi CRUD & Transaksi pada DAO (`TabunganDAO.java`)**
   - Menggunakan `DatabaseConnection` (`Connection` dan `DriverManager`) untuk menghubungkan aplikasi ke database.
   - Menggunakan `PreparedStatement` untuk operasi **Create** (`INSERT`), **Read** (`SELECT`), **Update** (`UPDATE`), dan **Delete** (`DELETE`).
   - Menerapkan transaksi (`conn.setAutoCommit(false)`, `conn.commit()`, dan `conn.rollback()`) saat menyimpan transaksi.
   - Menggunakan `ResultSet` untuk membaca data riwayat tabungan dari hasil kueri.

3. **Pola Thread (`DB on a thread > invokeLater > UI/GUI`) & Respon GUI (`CelengankuApp.java`)**
   - Saat tombol aksi diklik (*click handler*), tombol dinonaktifkan (*disable*) dan label status diubah (misalnya menjadi `"Saving..."` atau `"Loading..."`).
   - Proses akses database dijalankan di *background thread* (`new Thread(...)`) agar UI tidak *freeze*.
   - Setelah proses database selesai, pembaruan tampilan GUI dan pengaktifan kembali tombol dilakukan melalui `SwingUtilities.invokeLater(...)`.

---

## Screenshot Program
![Tampilan Celenganku](screenshot/gambar1.png)
