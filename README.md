# Tugas HRIS: Sistem Informasi Sumber Daya Manusia

Lengkapi `findByName` pada kedua repositori di `repository/memory`, lalu implementasikan `readFile` dan `updateDatabase` pada `FileDivisionRepository` dan `FileEmployeeRepository`.

## Penyimpanan berkas

Saat dijalankan dengan Gradle, aplikasi memuat divisi terlebih dahulu, lalu karyawan. Kedua berkas menggunakan UTF-8 tanpa baris judul.

| Berkas yang dipakai `App.java` | Format | Contoh |
| --- | --- | --- |
| `app/divisions-it.txt` | `id,nama_divisi` | `1,IT` |
| `app/employees.txt` | `id,nama_divisi,jabatan,nama_karyawan` | `1,IT,STAFF,Bambang Sudarso` |

- `findByName` mengembalikan objek pertama dengan nama yang sama persis atau `null` jika tidak ditemukan.
- `readFile` mengabaikan baris kosong, mempertahankan ID positif yang unik per berkas, dan menerima jabatan `STAFF`, `MANAGER`, atau `HEAD`. Ganti data lama hanya setelah pembacaan berhasil. Jika berkas tidak ditemukan, lempar `FileNotFoundException` dari paket `exception`. Jika format salah, lempar `IOException` dengan nama berkas dan nomor baris.
- Jika divisi tidak ditemukan, tampilkan peringatan di `System.err`, lewati karyawan tersebut, lalu lanjutkan membaca baris berikutnya.
- `updateDatabase` menulis ulang kedua berkas asal dengan data terkini. Riwayat kehadiran dan lembur hanya tersimpan di memori. Keluar tanpa memilih menu `7` akan membuang perubahan sejak penyimpanan terakhir.

## Panduan cabang

| Soal | Kode awal | Solusi |
| --- | --- | --- |
| Dasar: penyimpanan di memori | [`template`](https://github.com/xpaksi/asistensi-ddp2-case-study/tree/template) | [`solution`](https://github.com/xpaksi/asistensi-ddp2-case-study/tree/solution) |
| Tambahan: baca dan tulis berkas | [`template-with-file`](https://github.com/xpaksi/asistensi-ddp2-case-study/tree/template-with-file) | [`solution-with-file`](https://github.com/xpaksi/asistensi-ddp2-case-study/tree/solutin-with-file) |

Nama cabang solusi berkas di Git saat ini adalah `solutin-with-file`.

## Cara memulai

Gunakan JDK 17 atau lebih baru. Jalankan perintah berikut dari direktori utama proyek. Di Windows, ganti `./gradlew` dengan `.\gradlew.bat`.

| Tujuan | Perintah |
| --- | --- |
| Kompilasi | `./gradlew classes` |
| Jalankan aplikasi | `./gradlew --quiet --console=plain run` |
| Jalankan seluruh pengujian aktif | `./gradlew test` |
| Jalankan satu kelas uji | `./gradlew :app:test --tests '*DivisionRepositoryTest'` |

1. Jalankan `./gradlew :app:test --tests '*FileRepositoryTest'` untuk memeriksa pembacaan dan penyimpanan berkas.
2. Jalankan aplikasi dengan data awal. Menu `3` seharusnya menampilkan empat karyawan IT. Tambahkan divisi dan karyawan, pilih `7`, lalu `0`. Jalankan ulang dan periksa menu `3`.
3. Untuk menguji divisi yang tidak dikenal, tambahkan `5,KOMUNIKASI,STAFF,Rina` ke salinan data awal `employees.txt` dan gunakan salinan itu di `App.java`. Dengan `divisions-it.txt`, aplikasi harus memperingatkan pengguna tentang ID `5` dan tetap memuat empat karyawan IT.

## Perilaku setiap menu

| Pilihan | Masukan | Hasil yang diharapkan |
| --- | --- | --- |
| `1 → 1` Add Division | Nama divisi | Simpan divisi baru dan tampilkan ID-nya. |
| `1 → 2` Add Employee | Nama, ID divisi, ID jabatan | Daftarkan karyawan sesuai jabatan dan tampilkan ID-nya. Tolak jika divisi tidak ditemukan, jabatan tidak valid, atau kuota penuh. |
| `2` Remove Employee | ID karyawan | Hapus karyawan. Kuota jabatannya di divisi tersebut kembali tersedia. |
| `3` List Employees | — | Tampilkan ID, nama, nama divisi, dan jabatan setiap karyawan yang masih terdaftar. |
| `4` Attendance Report | ID karyawan, `1` hadir atau `2` tidak hadir | Tambahkan satu hari ke riwayat karyawan. Minta alasan hanya jika tidak hadir. |
| `5` Overtime Report | ID karyawan dan durasi dalam menit | Terima hanya laporan staf dengan durasi bilangan bulat positif. Simpan durasi laporan terbaru. |
| `6` Print Attendance | ID karyawan | Tampilkan nomor hari, status, dan alasan sesuai urutan laporan. Bedakan riwayat kosong dari ID yang tidak ditemukan. |
| `7` Update Database | — | Simpan divisi dan karyawan ke berkas asal. |
| `0` Exit | — | Akhiri aplikasi. |

Setelah setiap operasi, aplikasi harus kembali ke menu utama. Jika masukan tidak valid, tampilkan pesan yang mudah dipahami tanpa mengubah data atau menghentikan aplikasi.

## Tanggung jawab setiap kelas

Kode utama berada di [`app/src/main/java/id/ac/ui/cs/asistensi`](app/src/main/java/id/ac/ui/cs/asistensi). Ikuti alur satu permintaan: `App` membaca masukan, `HrisService` memeriksa aturan, lalu repositori atau objek karyawan menyimpan perubahan.

### Entitas dan kemampuan (`entity`, `behavior`)

| Kelas atau antarmuka | Perilaku yang harus dipastikan |
| --- | --- |
| `Division` | Menyimpan ID dan nama divisi. ID hanya boleh ditetapkan satu kali. |
| `Employee` | Kelas abstrak yang menyimpan ID, nama, divisi, dan riwayat kehadiran masing-masing karyawan. Mengimplementasikan `IAttendable` dan menyediakan `getPosition()` untuk diimplementasikan kelas turunannya. |
| `Position` | Enum jabatan. Nilai yang dikembalikan `getPosition()` harus sesuai dengan kelas karyawan. |
| `Staff` | ID jabatan `1`, nilai `STAFF`. Jumlahnya tidak dibatasi. Satu-satunya turunan `Employee` yang mengimplementasikan `IOvertimeEligible`. |
| `Manager` | ID jabatan `2`, nilai `MANAGER`. Maksimal **dua** manajer per divisi. |
| `Head` | ID jabatan `3`, nilai `HEAD`. Maksimal **satu** kepala divisi per divisi. |
| `Attendance` | Menyimpan status dan alasan untuk satu hari kehadiran. |
| `AttendanceStatus` | Enum dengan dua nilai: `ATTEND` dan `NOT_ATTEND`. |
| `IAttendable` | Mendefinisikan `reportAttendance(status, reason)` untuk semua karyawan. Setiap laporan valid menambah satu entri tanpa menimpa entri sebelumnya. |
| `IOvertimeEligible` | Mendefinisikan `reportOvertime(totalMinutes)` untuk karyawan yang berhak lembur. |

**Contoh riwayat:** jika seorang karyawan hadir lalu tidak hadir karena sakit, menu `6` harus menampilkan dua baris. Indeks `0` berarti hari pertama. Gunakan `-` jika tidak ada alasan.

```text
Day 1 | ATTEND | Reason: -
Day 2 | NOT_ATTEND | Reason: Sakit
```

### Repositori (`repository`, `repository/memory`)

| Antarmuka dan implementasi | Perilaku yang harus dipastikan |
| --- | --- |
| `IDivisionRepository` → `DivisionRepository` | `add` menyimpan dan mengembalikan divisi, `findById` mencari berdasarkan ID, dan `findAll` mengembalikan seluruh divisi. |
| `IEmployeeRepository` → `EmployeeRepository` | Menyediakan operasi yang sama untuk karyawan. `remove` hanya menghapus karyawan dengan ID yang diminta. |

Untuk data dari berkas, gunakan `addWithId` dan lanjutkan penomoran dari ID terbesar yang dimuat ditambah satu. Aturan berikut berlaku untuk penambahan baru dalam satu sesi dengan repositori yang awalnya kosong:

- Sebelum disimpan, ID objek adalah `0`. Saat `add` berhasil, repositori memberikan ID mulai dari `1` dan terus bertambah.
- Nomor ID divisi dan karyawan berjalan terpisah. Divisi pertama dan karyawan pertama sama-sama memiliki ID `1`.
- ID yang sudah diberikan tidak boleh berubah atau digunakan kembali. Jika karyawan `2` dihapus setelah karyawan `1` dan `2` terdaftar, karyawan berikutnya mendapat ID `3`.
- `findById` mengembalikan `null` jika data tidak ditemukan. Layanan bertanggung jawab menangani hasil tersebut.

### Layanan dan antarmuka terminal (`service`, `App`)

`IHrisService` mendefinisikan operasi yang dapat dipanggil `App`. `HrisService` mengimplementasikannya dan menerima `IEmployeeRepository` serta `IDivisionRepository` melalui konstruktor. Periksa aturan berikut pada setiap metode:

| Metode | Hasil yang diharapkan |
| --- | --- |
| `addDivision` | Tolak nama kosong atau yang hanya berisi spasi. Simpan divisi melalui repositori. |
| `addEmployee` | Validasi nama, divisi, dan ID jabatan. Periksa kuota hanya di divisi tujuan, lalu buat objek `Staff`, `Manager`, atau `Head` yang sesuai. |
| `removeEmployee` | Tolak ID yang tidak terdaftar. Setelah penghapusan, jabatan yang kosong boleh diisi karyawan baru. |
| `listEmployees` | Kembalikan seluruh karyawan yang masih terdaftar. |
| `reportAttendance` | Periksa ID dan status. Untuk `NOT_ATTEND`, tolak alasan `null`, kosong, atau hanya berisi spasi. Laporan yang ditolak tidak menambah hari. |
| `listAttendance` | Kembalikan riwayat milik karyawan yang diminta. Karyawan baru memiliki daftar kosong. ID yang tidak dikenal harus menghasilkan pesan kesalahan. |
| `reportOvertime` | Periksa hak lembur melalui `IOvertimeEligible` dan pastikan durasi lebih dari nol. Tolak permintaan manajer dan kepala divisi dengan pesan yang jelas. |

Gunakan `IllegalArgumentException` dengan pesan yang informatif untuk permintaan tidak valid. `App` membaca masukan, memanggil layanan, dan menampilkan hasil atau pesan kesalahan. Setelah menyiapkan objek di `main`, `App` harus mengakses data melalui layanan.

## Pengujian dan pengumpulan

Buka [direktori pengujian](app/src/test/java/id/ac/ui/cs/asistensi). `AppTest` berisi contoh pengujian JUnit 4. `DivisionRepositoryTest`, `EmployeeRepositoryTest`, dan `HrisServiceTest` menyediakan **31 metode latihan**. Baca komentar di atas setiap metode, siapkan data, panggil metode yang diuji, lalu periksa hasilnya dengan asersi. Hapus `@Ignore` setelah mengisi metode tersebut. Metode kosong tanpa `@Ignore` akan lulus tanpa memeriksa apa pun.

| Kelas uji | Fokus pengujian |
| --- | --- |
| `FileRepositoryTest` | Pemuatan ulang, penyimpanan, berkas hilang, dan divisi yang tidak ditemukan. |
| `AppTest` | Contoh pemeriksaan ID permanen dan hak lembur. |
| `DivisionRepositoryTest` | Kondisi awal, urutan ID, pencarian, dan daftar divisi. |
| `EmployeeRepositoryTest` | Urutan ID, pencarian, penghapusan, dan larangan memakai ulang ID. |
| `HrisServiceTest` | Validasi, kuota per divisi, pemilihan kelas karyawan, riwayat kehadiran, dan lembur. |

Untuk kasus yang harus ditolak, periksa jenis kesalahan **dan** pastikan data sebelumnya tetap utuh. Misalnya, setelah pendaftaran manajer ketiga ditolak, dua manajer awal harus tetap terdaftar dan divisi lain masih boleh menerima manajer.

Kumpulkan kode sumber Java, pengujian yang sudah dilengkapi, dan README berisi cara kompilasi serta menjalankan aplikasi. Sebelum mengumpulkan, pastikan seluruh latihan sudah aktif dan lulus, lalu coba masukan yang salah di terminal untuk memastikan aplikasi kembali ke menu utama.
