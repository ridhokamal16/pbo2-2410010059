# P01 - Halo Java
# 1. Output `HaloPBO2` (NetBeans Output & Versi Java)
<img width="761" height="380" alt="halopbo2 png" src="https://github.com/user-attachments/assets/fa7c723f-4040-444f-8ca9-578b2de6e289" />

# 2. Output `KartuMahasiswa` (NetBeans Output)
<img width="742" height="349" alt="kartumahasiswa png" src="https://github.com/user-attachments/assets/d367ad24-8dfd-4dd2-a71f-1e57c1dfc739" />

# 3. Riwayat `git log --oneline`
<img width="935" height="128" alt="git-log png" src="https://github.com/user-attachments/assets/e0d8728b-13eb-49af-a2e8-ef788330bf93" />
<img width="456" height="48" alt="image" src="https://github.com/user-attachments/assets/6eb7b247-6d83-4430-bd3c-ca08fe655409" />


# p04-layout-manager
# Jawaban pertanyaan refleksi pada bagian G:
Mengapa Null Layout dan Absolute Layout sebaiknya dihindari?   Karena posisi dan ukuran komponen diatur secara manual berdasarkan koordinat piksel mutlak, sehingga tampilan form tidak responsif—akan berantakan, terpotong, atau bertumpuk saat ukuran jendela diubah atau dibuka di layar dengan resolusi berbeda.

Jelaskan perbedaan perilaku FlowLayout dan GridLayout saat jendela dilebarkan:   
FlowLayout: Komponen mengalir berderet seperti teks; jika jendela dilebarkan, komponen tetap pada ukuran aslinya dan hanya bergeser menyesuaikan ruang baris.
GridLayout: Komponen dibagi rata dalam petak (grid); jika jendela dilebarkan, ukuran setiap komponen akan ikut meregang menyesuaikan ukuran petak selnya.

Apa fungsi Weight X dan Fill pada constraint GridBagLayout?   
Weight X: Menentukan seberapa besar bagian ruang horizontal tambahan yang akan diterima komponen saat jendela dilebarkan.
Fill: Mengatur apakah komponen akan ikut meregang (stretch) untuk mengisi penuh area sel secara horizontal, vertikal, atau keduanya.

Mengapa formPanel dibungkus isiPanel dan diletakkan di North?   
Agar komponen form peninputan tersusun rapi di bagian atas (top) dan tidak ikut merenggang ke bawah memenuhi seluruh halaman saat jendela ditinggikan.

Sebutkan dua prinsip desain yang Anda terapkan pada Form Anggota Perpustakaan dan tunjukkan buktinya:   Keselarasan/Alignment (Visual Order): Semua label dan kotak teks tersusun lurus dan sejajar di dalam panel.
Konsistensi Jangkauan Ruang (Spacing): Penggunaan jarak (margin/padding) antar komponen yang seragam sehingga form terlihat rapi dan profesional.
[Pertanyaan refleksi G.txt](https://github.com/user-attachments/files/33916698/Pertanyaan.refleksi.G.txt)


# Foto sketsa form dan tabel rancangan;
<img width="720" height="1280" alt="WhatsApp Image 2026-10-16 at 20 41 18" src="https://github.com/user-attachments/assets/16b56bc8-5619-441d-b7a9-38bb7b84f1ad" />
<img width="720" height="1280" alt="WhatsApp Image 2026-10-16 at 20 30 12" src="https://github.com/user-attachments/assets/d8fefaee-d095-48d7-a4ef-3661ad27221a" />



# Dua tangkapan layar (screenshot) FormAnggotaPerpustakaan saat dijalankan: ukuran awal dan saat dilebarkan.
<img width="672" height="433" alt="Screenshot 2026-10-16 193947" src="https://github.com/user-attachments/assets/f01682e7-3c85-428a-a618-508f5397451f" />
<img width="421" height="440" alt="Screenshot 2026-10-16 193926" src="https://github.com/user-attachments/assets/be653d57-c550-44d1-a408-7249f2771050" />


# Satu tangkapan layar (screenshot) tab Design FormAnggotaPerpustakaan yang memperlihatkan susunan panel dan layout di jendela Navigator.
<img width="223" height="129" alt="Screenshot 2026-10-16 195607" src="https://github.com/user-attachments/assets/d1f04517-3dd5-4511-9bc5-4d0a1cfc1e98" />
<img width="276" height="353" alt="Screenshot 2026-10-16 195552" src="https://github.com/user-attachments/assets/1d897030-4eab-4615-8dd2-c56378caff21" />


# Jawaban eksperimen Praktikum 2 dan Praktikum 4, serta saran dari teman pada Tahap 4.
[Eksperimen praktikum 2.txt](https://github.com/user-attachments/files/33916753/Eksperimen.praktikum.2.txt)
[Eksperimen praktikum 4.txt](https://github.com/user-attachments/files/33916756/Eksperimen.praktikum.4.txt)
Nomor 1 (Weight X menjadi 0.0):
Kotak isian (namaField) tidak ikut melebar saat jendela dilebarkan, ukurannya tetap seperti semula karena tidak ada alokasi penambahan ukuran (weight).

Nomor 2 (Direction dari North ke Center):
formPanel akan ikut meregang (stretch) memenuhi ruang kosong secara vertikal saat jendela ditinggikan, tidak seperti posisi North yang ukurannya tetap di atas.

Nomor 3 (Hapus setMinimumSize):
Bagian bawah form atau tombol (seperti tombol Batal/Simpan) akan lebih dulu terpotong/rusak karena jendela bisa diperkecil secara bebas tanpa batas minimum.

# Deklarasi penggunaan AI: sebutkan alat yang dipakai dan untuk keperluan apa, atau buat pernyataan jika tidak memakai AI.
[Deklarasi AI.txt](https://github.com/user-attachments/files/33916763/Deklarasi.AI.txt)
Saya menggunakan AI untuk:
-Membuat code untuk file Readme
-Menjawab Eksperimen 2 dan 4
-Menjawab pertanyaan refleksi pada bagian G
-untuk mengecek apakah tugas sudah sesuai dengan kriteria penilaian



# p05-event-handling
# Tabel pengamatan Praktikum 2 yang sudah diisi:
<img width="475" height="172" alt="Screenshot 2026-10-24 094356" src="https://github.com/user-attachments/assets/2548790d-d2f7-4b35-ae17-589d5843f833" />


# Jawaban eksperimen Praktikum 3 dan Praktikum 4:
1.Berapa kali pesan tercetak setiap pilihan diganti?
Tercetak 2 kali.   
Alasan: Karena setiap pergantian pilihan melibatkan dua status perubahan, yaitu item lama yang dilepas (deselected) dan item baru yang dipilih (selected).

2.Mengapa hasil yang tampil terlambat satu karakter?
Karena event keyPressed merespons saat tombol mulai ditekan, sebelum karakter tersebut benar-benar dimasukkan ke dalam komponen teks. Akibatnya, fungsi konversi() membaca nilai teks sebelum karakter terakhir sempat terbaca.

3.Apa yang muncul di jendela Output jika blok try-catch dihapus dan diketik huruf?
Muncul pesan error berupa NumberFormatException.   
Alasan: Program gagal mengonversi input huruf/teks biasa menjadi tipe data angka (seperti double atau int), sehingga terjadi kesalahan (exception) yang menghentikan proses konversi.
[Eksperimen Praktikum 3-p05.txt](https://github.com/user-attachments/files/33916785/Eksperimen.Praktikum.3-p05.txt)
[eksperimen praktikum 4-p05.txt](https://github.com/user-attachments/files/33916791/eksperimen.praktikum.4-p05.txt)
Pertanyaan 1:
Berapa kali pesan tercetak? 
Tercetak 2 kali.   
Alasan: Karena ada dua event handler yang aktif secara bersamaan (ekspresi lambda di konstruktor dan method actionPerformed dari menu Events), sehingga keduanya sama-sama menjalankan perintah saat tombol diklik.
Mengapa satu tombol sebaiknya hanya memakai satu cara? 
Agar kode lebih bersih, terhindar dari duplikasi eksekusi aksi, dan tidak membingungkan saat proses debugging.

Pertanyaan 2:
Tab Design: Menambahkan komponen tombol baru (Button) ke dalam form, mengubah teks atau labelnya menjadi %, serta mengatur nama variabelnya (misal: modButton).
Tab Source: Menambahkan kode event handler atau fungsi logika perhitungan matematika yang menggunakan operator modulus (%) untuk menghitung sisa bagi.

Pertanyaan 3:
Mengapa kursor langsung berada di isian pertama? 
Karena pada baris kode tombol Hapus terdapat perintah pemfokusan (seperti .requestFocus()) yang sengaja diarahkan ke kolom isian pertama agar pengguna bisa langsung mengetik kembali tanpa harus mengklik kolom tersebut secara manual.


# Peta event pada FormAnggotaPerpustakaan:
<img width="211" height="165" alt="Screenshot 2026-10-24 101803" src="https://github.com/user-attachments/assets/7c69d3c7-c305-4694-8120-f91f0f537ee1" />
<img width="206" height="167" alt="Screenshot 2026-10-24 101630" src="https://github.com/user-attachments/assets/26227758-5c5b-46df-aa40-f7f04e55b796" />
<img width="182" height="159" alt="Screenshot 2026-10-24 101621" src="https://github.com/user-attachments/assets/9e290ca3-8415-4281-9089-29dea6a7bb08" />
<img width="209" height="175" alt="Screenshot 2026-10-24 101602" src="https://github.com/user-attachments/assets/22ef997d-17c4-4b99-a2b3-d78976024659" />
<img width="202" height="159" alt="Screenshot 2026-10-24 101456" src="https://github.com/user-attachments/assets/986cac7a-812d-4ef3-823a-37302eb84a32" />


# Tangkapan layar jendela Properties bagian Events untuk tombol Daftar:
<img width="201" height="154" alt="Screenshot 2026-10-24 095744" src="https://github.com/user-attachments/assets/de545dde-3fd3-40a2-9bd2-f1dcb892bc7c" />


# Tangkapan layar dialog ringkasan:
<img width="808" height="379" alt="Screenshot 2026-10-24 095954" src="https://github.com/user-attachments/assets/b1b31621-91df-49bc-9525-257c5815938d" />

# Tangkapan layar dialog konfirmasi keluar:
<img width="773" height="380" alt="Screenshot 2026-10-24 100013" src="https://github.com/user-attachments/assets/3c495d0d-44a5-4d0e-bd00-6a7050f102b4" />


# Deklarasi penggunaan AI :
Saya Menggunakan Ai untuk :
1. Mengembangkan Form Anggota Perpustakaan
2. Menjawab Eksperimen
3. Mengecek Apakah Tugas sudah sesuai dengan kriteria penilaian

[Deklarasi AI p05.txt](https://github.com/user-attachments/files/33916822/Deklarasi.AI.p05.txt)

# p06-validasi-input :
# Foto atau pindaian lembar peer review yang Anda terima dari teman:

# Tabel singkat berisi temuan dari teman, perbaikan yang Anda lakukan, dan commit yang memuat perbaikan tersebut:

# Tangkapan layar (screenshot) form dengan pesan kesalahan:
<img width="370" height="349" alt="Screenshot 2026-11-01 211114" src="https://github.com/user-attachments/assets/2fdcda3c-34a3-469e-90af-4e41f0ad0894" />

# Tangkapan layar (screenshot) jendela Navigator yang memperlihatkan label pesan:
<img width="179" height="188" alt="Screenshot 2026-11-01 211202" src="https://github.com/user-attachments/assets/fe685240-f54e-4b12-8c77-1aa09900b7de" />

# Jawaban eksperimen Praktikum 4:
[Upl1. Ketik huruf pada isian NPM. Apa yang terjadi dan baris mana di npmFieldKeyTyped yang menyebabkannya?
   Jawaban: Huruf tidak tertulis / diabaikan pada input NPM karena handler keyTyped menyaring karakter non-digit dan memanggil evt.consume() (pada implementasi praktikum, baris pengecekan `!Character.isDigit(c)` yang diikuti `evt.consume()`, kecuali tombol kontrol seperti Backspace/Delete).

2. Isi email dengan siti@, lalu tekan Tab. Kapan pesan kesalahan muncul?
   Jawaban: Pesan kesalahan muncul saat event focusLost terpicu ketika fokus berpindah dari emailField (misalnya setelah menekan Tab atau klik komponen lain), karena validasi format email dijalankan saat kehilangan fokus.

3. Klik isian Nama tanpa mengetik, lalu tekan Tab. Mengapa tidak ada pesan kesalahan?
   Jawaban: Pada pemeriksaan focusLost untuk Nama (jika hanya mengecek format/isi saat tidak kosong atau belum memanggil Validator.wajibDiisi), kolom kosong yang hanya dilewati tidak memunculkan pesan error di label validasi; validasi wajib diisi baru dicegah/ditampilkan saat tombol Daftar ditekan (dan pada praktikum ini juga menyoroti perlunya konsistensi pemeriksaan focusLost agar error langsung terlihat).

4. Centang persetujuan, lalu klik Daftar dengan form kosong. Isian mana yang mendapat fokus?
   Jawaban: npmField mendapat fokus pertama (requestFocusInWindow()), karena NPM adalah field pertama pada urutan pengisian form dan menjadi titik awal koreksi saat validasi gagal.

5. Tekan tombol Alt bersama huruf N. Isian mana yang mendapat fokus, dan properti apa yang mengaturnya?
   Jawaban: npmField mendapat fokus (pada FormAnggota, NpmLabel dipasang labelFor ke NpmField dan displayedMnemonic 'N'; pada label Nama, pasangan displayedMnemonic dan labelFor menghubungkan label secara semantik/aksesibilitas ke field Nama agar alat bantu baca mengenali pasangannya dan pintasan keyboard memindahkan fokus ke field terkait).

6. Isi beberapa isian, lalu klik Batal dan pilih No. Apakah data tetap ada?
   Jawaban: Ya, data tetap ada karena memilih "No" pada dialog konfirmasi membatalkan aksi reset/penutupan, sehingga isian tidak dikosongkan.oading eksperimen.praktikum.4-p06.txt…]()
[eksperimen.praktikum.4-p06.txt](https://github.com/user-attachments/files/37100436/eksperimen.praktikum.4-p06.txt)
   


# Deklarasi penggunaan AI: alat yang dipakai dan untuk keperluan apa, atau pernyataan tidak memakai AI:
Saya menggunakan AI untuk:
-Membuat code untuk file Readme
-Menjawab Eksperimen 4
-untuk mengecek apakah tugas sudah sesuai dengan kriteria penilaian
[Deklarasi.AI p06.txt](https://github.com/user-attachments/files/34239188/Deklarasi.AI.p06.txt)


# p07-tabel-dan-menu
# jawaban eksperimen Praktikum 5:
1. Di KontakTableModel, jadikan baris fireTableRowsInserted sebagai komentar, lalu tambah kontak baru. Apakah tabel langsung berubah?
Jawaban: Tidak. Tabel tidak langsung memperbarui tampilannya karena fungsi pemberitahuan perubahan data (fireTableRowsInserted) dinonaktifkan.   

2. Di method barisTerpilih, ganti isinya menjadi return KontakTable.getSelectedRow();. Cari kata "ah", pilih Ahmad Fauzi, lalu klik Hapus dan pilih No. Nama siapa yang muncul di dialog konfirmasi?
Jawaban: Nama baris yang salah atau tidak sesuai, karena getSelectedRow() mengambil indeks tampilan yang terfilter, bukan indeks model data aslinya.   

3. Di konstruktor DialogKontak, ubah parameter true menjadi false. Saat dialog terbuka, coba klik jendela utama. Apa yang terjadi?
Jawaban: Dialog menjadi non-modal, sehingga jendela utama dapat diklik dan diakses kembali meskipun dialog masih terbuka.   

4. Tekan Ctrl+N, Ctrl+E, dan Ctrl+D. Mengapa Ctrl+E dan Ctrl+D tidak bekerja saat tidak ada baris yang dipilih?Jawaban: Karena aksi Edit dan Delete memerlukan baris data tertentu pada tabel untuk dipilih terlebih dahulu sebelum bisa diproses.   

5. Di tab Design, ubah accelerator hapusttem menjadi tombol Delete tanpa Ctrl. Baris apa yang berubah di initComponents()?
Jawaban: Baris kode pengaturan accelerator (pintas tombol) pada menu item tersebut, yang mengubah kombinasi tombol dari menggunakan CTRL_MASK menjadi tombol DELETE tunggal.   

6. Ubah deklarasi atribut menjadi private KontakTableModel model; lalu isi model = new KontakTableModel(); setelah initComponents(). Pesan error apa yang muncul dan mengapa?
Jawaban: Muncul error karena pembuatan objek model baru setelah initComponents() membuat tabel kehilangan sinkronisasi atau tidak terhubung dengan model komponen GUI yang sebenarnya. 
[eksperimen praktikum 5-p07.txt](https://github.com/user-attachments/files/34239468/eksperimen.praktikum.5-p07.txt)



# Tautan video demo mini proyek Katalog Buku Perpustakaan (maksimal 3 menit) yang memperlihatkan semua fitur pada tabel bagian D, termasuk sekilas tab Design dan jendela Navigator;

# Deklarasi penggunaan AI: alat yang dipakai dan untuk keperluan apa, atau pernyataan tidak memakai AI:[deklrasi AI p07.txt](https://github.com/user-attachments/files/34239460/deklrasi.AI.p07.txt)
deklrasi AI :
1.memperbaiki code yang error
2.mengecek apakah sudah sesuai kriteria di modul
3.menjawab eksperimen 5


# p010-mvc-siperpus
# Jawaban eksperimen Praktikum 6;
[Jawaban eksperimen praktikum 6.txt](https://github.com/user-attachments/files/35537358/Jawaban.eksperimen.praktikum.6.txt)Jawaban eksperimen praktikum 6

1.Mengganti BukuDaoMemori.denganContoh() menjadi new BukuDaoMemori():
  
  Yang tampil: Tabel data buku kosong (0 baris, Menampilkan 0 buku) karena tidak ada data awal yang dimuat.
  
  Kelas yang perlu diubah: Tidak ada kelas lain yang wajib diubah cukup untuk menampilkan kondisi kosong tersebut;    cukup di AplikasiBuku saja (atau jika ingin mengisi data secara terprogram, barulah memanggil dao.tambah(...) di tempat perakitan aplikasi).


2.Menambahkan buku berkode PBO-001:

  Setelah muncul pesan kesalahan kode ganda, dialog Tambah Buku muncul kembali dengan seluruh isian sebelumnya  tetap terisi (kode, judul, penulis, tahun, dan stok) karena di BukuController.tambah() variabel isian hasil dialog dikirimkan kembali sebagai argumen awal pada perulangan while (true). Pengguna tinggal memperbaiki kode tanpa mengetik ulang data lainnya.


3.Memindahkan dao.hapus(...) ke dalam PanelBuku:

  Kelas yang harus diimpor: BukuDao (dari id.ac.uniska.pbo2.siperpus.dao) dan kemungkinan Buku / List jika mengolah data/modelnya.

  Alasan melanggar MVC: View (PanelBuku) seharusnya hanya mengatur tampilan dan interaksi UI, sedangkan akses/manipulasi data melalui DAO adalah tugas model/controller. Jika view memanggil DAO langsung, view menjadi terikat pada logika penyimpanan data dan melanggar aturan bahwa view tidak memanggil DAO secara langsung.


4.Menambahkan List<Buku> stokHabis(); pada interface BukuDao:

  Kelas yang langsung gagal dikompilasi: BukuDaoMemori (serta implementasi BukuDao lain yang ada, seperti BukuDaoJdbc jika sudah dibuat).

  Alasan: Di Java, kelas yang mengimplementasikan (implements) sebuah interface wajib mengimplementasikan seluruh method abstrak di dalamnya; jika belum, kompilator akan menolaknya.


5.Menambahkan tombol Cetak ke PanelBuku tanpa membuat event:

  Kelas yang perlu diubah: BukuController (dan tambahkan getter tombolnya di PanelBuku agar controller dapat memasang ActionListener).

  Alasan bukan PanelBuku: Sesuai pola MVC pada modul, view hanya menyediakan komponen dan getter, sedangkan penanganan aksi/logika saat tombol ditekan diatur oleh controller.

# Deklarasi penggunaan AI: alat yang dipakai dan untuk keperluan apa, atau pernyataan tidak memakai AI.
[Deklarasi penggunaan AI P10.txt](https://github.com/user-attachments/files/35537369/Deklarasi.penggunaan.AI.P10.txt)


# p11-jdbc-dasar
# Tangkapan layar (screenshot) keluaran CrudAnggotaKonsol:
<img width="313" height="24" alt="Screenshot 2026-12-03 091915" src="https://github.com/user-attachments/assets/6b3ed854-ee85-4bcb-9850-9994241d0154" />
<img width="623" height="21" alt="Screenshot 2026-12-03 091902" src="https://github.com/user-attachments/assets/a629454f-97aa-494e-a699-b25a693d0a02" />
<img width="406" height="257" alt="Screenshot 2026-12-03 091840" src="https://github.com/user-attachments/assets/f34d626e-0381-482b-b8d2-f4e3482b72d5" />
<img width="336" height="331" alt="Screenshot 2026-12-03 091826" src="https://github.com/user-attachments/assets/5ef0c8b6-3782-42e6-8f8f-516adf880c4f" />

# Jawaban eksperimen Praktikum 6:
[jawaban_eksperimen_praktikum_6.txt](https://github.com/user-attachments/files/35774033/jawaban_eksperimen_praktikum_6.txt)
A. JAWABAN EKSPERIMEN PRAKTIKUM 6 (SQL INJECTION & PENGUJIAN ERROR)

1. Klik Stop di Laragon, lalu jalankan UjiKoneksi. Pesan apa yang muncul?
   Jawaban:
   Muncul pesan "Koneksi gagal: Communications link failure" (atau "Connection refused: connect") yang ditangkap oleh blok catch (SQLException e) pada kelas UjiKoneksi. Hal ini terjadi karena layanan server database MySQL di Laragon sedang dalam keadaan berhenti (mati), sehingga driver JDBC tidak dapat membuka sambungan jaringan ke port 3306 di localhost.

2. Ganti nama config.properties menjadi config.txt, lalu jalankan UjiKoneksi. Exception apa yang terjadi dan dari method mana?
   Jawaban:
   Terjadi exception java.lang.IllegalStateException dengan pesan:
   "File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties."
   Exception tersebut dilempar dari method privat bacaKonfigurasi() pada kelas KoneksiDatabase (yang dipanggil oleh method KoneksiDatabase.buka()).

3. Di CrudBukuKonsol, ubah kode PBO-101 menjadi PBO-001. Mengapa INSERT ditolak? Constraint apa yang bekerja?
   Jawaban:
   Perintah INSERT ditolak oleh MySQL dengan melemparkan java.sql.SQLIntegrityConstraintViolationException ("Duplicate entry 'PBO-001' for key 'buku.kode'").
   Constraint yang bekerja adalah constraint UNIQUE pada kolom `kode` di tabel `buku` (kode 'PBO-001' sudah terdaftar pada data awal database, sehingga tidak boleh ada dua baris buku dengan kode yang sama).

4. Di method cariJudul, apa yang terjadi jika baris ps.setString(1, "%" + kata + "%") dihapus?
   Jawaban:
   Terjadi java.sql.SQLException dengan pesan "No value specified for parameter 1". Hal ini terjadi karena perintah SQL pada method cariJudul memiliki satu placeholder tanda tanya (?) pada klausa `WHERE judul LIKE ?`, namun nilai parameternya tidak pernah diisi sebelum ps.executeQuery() dijalankan.



B. PENJELASAN TAMBAHAN LATIHAN MANDIRI (CRUD ANGGOTA)

Mengapa MySQL menolak penghapusan anggota dengan NPM 2410010001?
   Jawaban:
   Anggota dengan NPM 2410010001 (id = 1, atas nama Siti Rahmah) masih memiliki data transaksi yang tercatat pada tabel `peminjaman` (kolom `anggota_id = 1`). Karena tabel `peminjaman` memiliki constraint FOREIGN KEY (`fk_peminjaman_anggota`) yang merujuk ke `anggota(id)` tanpa opsi ON DELETE CASCADE, MySQL menolak penghapusan baris induk demi menjaga integritas referensial (referential integrity) data.
   
# Deklarasi penggunaan AI: alat yang dipakai dan untuk keperluan apa, atau pernyataan tidak memakai AI:
[deklarasi_penggunaan_ai.txt](https://github.com/user-attachments/files/35774052/deklarasi_penggunaan_ai.txt)
Alat AI yang Digunakan:
Gemini (Google)

Tujuan dan Bentuk Penggunaan:
1. Memandu langkah demi langkah pengerjaan praktikum mulai dari persiapan database MySQL, konfigurasi proyek Maven dan MySQL Connector/J, hingga pengujian koneksi JDBC.
2. Membantu merapikan penulisan sintaks kode Java dari modul praktikum (KoneksiDatabase, UjiKoneksi, CrudBukuKonsol, DemoSqlInjection) serta menyusun struktur method pada kelas latihan mandiri CrudAnggotaKonsol dengan PreparedStatement dan try-with-resources.
3. Membantu menyelesaikan kendala teknis saat proses pembangunan proyek (struktur tag pom.xml) dan pengelolaan Git/GitHub (.gitignore serta sinkronisasi branch saat git push).
4. Membantu memverifikasi pemahaman konsep atas hasil eksperimen Praktikum 6 dan constraint basis data.


# p12-dao-jdbc-siperpus
# Jawaban eksperimen praktikum 6
[jawaban_eksperimen_6.txt](https://github.com/user-attachments/files/36275688/jawaban_eksperimen_6.txt)
1. Persistensi Data (Tambah Buku Lalu Tutup & Buka Kembali Aplikasi)
- Hasil pengamatan:
  Buku baru yang ditambahkan melalui aplikasi langsung tersimpan ke tabel `buku` di database `pbo2_perpustakaan` pada MySQL. Saat aplikasi ditutup lalu dijalankan kembali, data buku baru tersebut tetap muncul.
- Perbandingan dengan Pertemuan 10 (BukuDaoMemori):
  Pada `BukuDaoMemori`, data hanya disimpan di `List` dalam memori RAM (`ArrayList`), sehingga seluruh perubahan hilang ketika aplikasi ditutup. Pada `BukuDaoJdbc`, operasi `tambah`, `ubah`, dan `hapus` dieksekusi ke MySQL melalui `PreparedStatement`, sehingga data bersifat persisten lintas sesi aplikasi.

2. Penghapusan Buku yang Masih Direferensikan (PBO-001)
- Hasil pengamatan:
  Saat buku `PBO-001` dipilih lalu tombol Hapus ditekan, penghapusan ditolak dan aplikasi menampilkan dialog kesalahan.
- Penyebab & sumber pesan:
  Tabel `peminjaman` memiliki foreign key (`fk_peminjaman_buku`) yang mengacu ke kolom `id` pada tabel `buku`, dan pada data awal `PBO-001` sudah tercatat di riwayat `peminjaman`. Ketika `DELETE FROM buku WHERE id = ?` dijalankan, MySQL melempar `SQLIntegrityConstraintViolationException`. Di `BukuDaoJdbc.hapus(int id)`, exception tersebut ditangkap dan dibungkus menjadi `DataAksesException` dengan pesan bahwa buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman, lalu ditampilkan ke pengguna oleh `BukuController.jalankan(...)` melalui `view.tampilkanKesalahan(...)`.

3. Perilaku Saat Layanan MySQL Dimatikan Lalu Klik Cari
- Hasil pengamatan:
  Ketika MySQL di Laragon dihentikan (Stop) lalu tombol Cari ditekan, aplikasi tidak crash dan menampilkan pesan kesalahan akses data beserta detail penyebab koneksi gagal. Setelah MySQL dinyalakan kembali dan tombol Cari ditekan lagi, data kembali tampil normal.
- Alasan:
  Setiap operasi di `BukuDaoJdbc` membuka koneksi baru lewat `Database.buka()` di dalam blok `try-with-resources`. Saat MySQL mati, `DriverManager.getConnection(...)` melempar `SQLException`, yang diubah menjadi `DataAksesException` dan ditangani oleh `BukuController.jalankan(...)` untuk menampilkan pesan kesalahan yang ramah pengguna.

4. Perubahan Data Langsung di Database (GIT-001) Lalu Klik Cari
- Hasil pengamatan:
  Setelah judul buku dengan kode `GIT-001` diubah langsung di database menjadi `Pro Git Edisi 2` lalu tombol Cari diklik di aplikasi, baris pada tabel GUI langsung memperbarui judul tersebut.
- Alasan:
  `BukuController.muatData()` tidak membaca cache lama di memori, melainkan memanggil `dao.semua()` atau `dao.cari(...)` pada `BukuDaoJdbc`, yang menjalankan query `SELECT` langsung ke tabel `buku` di MySQL setiap kali aksi pencarian/pemuatan dijalankan.

5. Pengujian Sementara dengan BukuDaoMemori Saat MySQL Mati
- Hasil pengamatan:
  Jika pembuatan DAO diubah sementara menjadi `BukuDaoMemori.denganContoh()`, aplikasi tetap dapat berjalan dan menampilkan data contoh di memori meskipun layanan MySQL dimatikan. Namun, data yang ditambah/diubah/dihapus tidak tersimpan ke MySQL dan akan hilang saat aplikasi ditutup.
- Makna arsitektural:
  Karena `BukuController` dan `PanelBuku` bergantung pada abstraksi interface DAO (`bukuDao` / `BukuDao`) dan bukan implementasi konkretnya, penggantian sumber data dari memori ke MySQL (atau sebaliknya) dapat dilakukan tanpa mengubah logika view maupun alur kontrol utama.

# Deklarasi Penggunaan AI[Deklarasi Penggunaan AI p12.txt](https://github.com/user-attachments/files/36275708/Deklarasi.Penggunaan.AI.p12.txt)

Dalam pengerjaan praktikum ini, saya menggunakan asisten AI sebagai alat bantu belajar dan debugging, meliputi:
1. Penyesuaian konfigurasi `pom.xml`, struktur paket/file (`Database.java`, `DataAksesException.java`, `BukuDaoJdbc.java`, `BukuController.java`, dan kelas aplikasi utama), serta penyelarasan nama kelas, interface, dan method agar sesuai dengan kode proyek sebelumnya.
2. Penelusuran penyebab pesan error kompilasi dan runtime selama pengembangan serta alur perintah Git (`git status`, `git add`, `git commit`, `git pull --rebase`, dan `git push`) melalui Command Prompt.
3. Penyusunan draf penjelasan hasil eksperimen dan perapian dokumentasi.

Seluruh kode, pengujian aplikasi terhadap database MySQL (`pbo2_perpustakaan`), verifikasi hasil eksperimen, serta push ke repository GitHub telah saya periksa, jalankan, dan pertanggungjawabkan sendiri.


# p13-exception-junit
# Tangkapan layar (screenshot) panel Test Results yang menunjukkan 33 test lulus tanpa mengubah file test;
<img width="658" height="359" alt="Screenshot 2026-12-19 123350" src="https://github.com/user-attachments/assets/12a1d015-cf75-49a9-8094-72ef847193f1" />


# Catatan hasil eksperimen Praktikum 6;
[UploEksperimen 1: Mengubah DENDA_PER_HARI dari 1000 menjadi 2000
Perubahan:
Pada PeminjamanService.java, konstanta DENDA_PER_HARI diubah menjadi 2000.

Test yang Gagal:
1. PeminjamanServiceTest.kembaliTerlambatDikenaiDenda()
   - Penyebab: Assertion gagal karena nilai denda aktual menjadi 6000 (3 hari x 2000),
     sedangkan nilai yang diharapkan (expected) adalah 3000.
2. PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(int, long)
   - Baris data (1, 1000) -> gagal karena aktual 2000, harapan 1000.
   - Baris data (5, 5000) -> gagal karena aktual 10000, harapan 5000.

Kesimpulan:
Unit test berhasil mendeteksi perubahan konstanta bisnis (tarif denda per hari)
yang tidak sesuai dengan spesifikasi aturan perpustakaan.


Eksperimen 2: Menghapus Math.max(0, hariTerlambat) pada hitungDenda
Perubahan:
Pada method hitungDenda di PeminjamanService.java, baris:
  return Math.max(0, hariTerlambat) * DENDA_PER_HARI;
diubah menjadi:
  return hariTerlambat * DENDA_PER_HARI;

Test yang Gagal:
1. PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(int, long)
   - Baris data (-2, 0) -> gagal karena hasil aktual bernilai -2000,
     sedangkan nilai yang diharapkan adalah 0.

Kesimpulan:
Tanpa Math.max(0, hariTerlambat), pengembalian buku lebih cepat dari jatuh tempo
menghasilkan denda negatif. Test kasus batas (boundary/negative value) sangat penting
untuk menjaga logika perhitungan tetap valid.


Eksperimen 3: Mengomentari pemeriksaan sudahKembali() pada kembalikan
Perubahan:
Pada method kembalikan di PeminjamanService.java, blok pengecekan:
  if (peminjaman.sudahKembali()) {
      throw new AturanPeminjamanException("Buku pada peminjaman ini sudah dikembalikan.");
  }
dijadikan komentar.

Test yang Gagal:
1. PeminjamanServiceTest.kembalikanDuaKaliDitolak()
   - Penyebab: assertThrows gagal karena method kembalikan tidak melempar
     AturanPeminjamanException saat dipanggil kedua kalinya untuk peminjaman
     yang sama (dan stok buku berisiko bertambah dua kali).

Kesimpulan:
Pemeriksaan status transaksi (sudahKembali) wajib ada untuk mencegah inkonsistensi
data transaksi dan kesalahan jumlah stok buku.


Eksperimen 4: Menghapus anotasi @BeforeEach pada PeminjamanServiceTest
Perubahan:
Menghapus anotasi @BeforeEach di atas method siapkanData() pada kelas
PeminjamanServiceTest.java.

Test yang Gagal / Error:
- Hampir seluruh method test di PeminjamanServiceTest mengalami Error
  (NullPointerException).
- Penyebab: Karena siapkanData() tidak lagi dijalankan sebelum setiap test,
  objek bukuDao, peminjamanDao, service, buku, dan anggota tetap bernilai null
  ketika test dieksekusi.

Kesimpulan:
Anotasi @BeforeEach memastikan setiap unit test berjalan dengan data awal yang
bersih, terisolasi, dan tidak saling memengaruhi satu sama lain.ading catatan_hasil_eksperimen_praktikum_6.txt…]()


# Deklarasi penggunaan AI: alat yang dipakai dan untuk keperluan apa, atau pernyataan tidak memakai AI.
[deklarasi_penggunaan_aiP13.txt](https://github.com/user-attachments/files/36579805/deklarasi_penggunaan_aiP13.txt)
DEKLARASI PENGGUNAAN AI

Alat AI yang Digunakan:
- Gemini (Google)

Keperluan Penggunaan:
1. Memandu langkah demi langkah pengerjaan modul Praktikum 13 (mulai dari pembuatan
   proyek Maven p13-exception-junit, penyusunan package dan kelas model/DAO/service/util,
   hingga pengujian dengan JUnit 5).
2. Merapikan sintaks kode dari teks PDF modul yang mengalami kesalahan pembacaan/OCR
   (seperti penulisan anggotaId, cariId, dan pola regex pada kelas Validator).
3. Membantu troubleshooting error selama praktikum berlangsung, antara lain:
   - Penyesuaian nama interface BukuDao dan kontrak method pada BukuDaoMemori.
   - Penempatan file unit test (ValidatorTest, PeminjamanServiceTest, PerpanjanganTest)
     ke dalam Test Packages agar dependensi JUnit dikenali.
4. Membantu menyusun panduan perintah Git/GitHub (robocopy, .gitignore, add, commit,
   dan push) serta merapikan catatan hasil eksperimen Praktikum 6.

# p14-transaksi-laporan
# Jawaban eksperimen Praktikum 6 dan Tugas 2
[UplJAWABAN EKSPERIMEN PRAKTIKUM 6 (MODUL P14 - TRANSAKSI, LAPORAN, DAN UJI KEGUNAAN)

1. Di LaporanDaoJdbc.peminjamanAktif, ganti IS NULL menjadi = NULL. Apa yang tampil di halaman Peminjaman? Kembalikan seperti semula.
Jawaban:
Ketika kondisi `WHERE p.tanggal_kembali IS NULL` diubah menjadi `WHERE p.tanggal_kembali = NULL`, tabel "Buku yang belum dikembalikan" pada halaman Peminjaman akan tampil kosong (tidak ada baris data yang muncul).
Hal ini terjadi karena di dalam SQL, nilai NULL merepresentasikan nilai yang tidak diketahui atau tidak ada, sehingga operator perbandingan `=` terhadap NULL tidak pernah menghasilkan nilai benar (selalu menghasilkan UNKNOWN). Oleh karena itu, pemeriksaan nilai kosong di SQL wajib menggunakan operator `IS NULL` atau `IS NOT NULL`.

2. Pinjamkan buku kepada anggota yang sama sampai empat kali. Pesan apa yang muncul, dan kelas mana yang menghasilkannya?
Jawaban:
Saat mencoba meminjam buku ke-4 untuk anggota yang sama (yang masih memiliki 3 peminjaman aktif/belum dikembalikan), transaksi ditolak dan muncul dialog peringatan bahwa batas maksimal peminjaman aktif telah tercapai (misalnya: "Anggota sudah mencapai batas maksimal peminjaman.").
Pesan ini dihasilkan oleh aturan bisnis di kelas `PeminjamanService` (paket `id.ac.uniska.pbo2.siperpus.service`) yang melempar `AturanPeminjamanException`, lalu ditangkap oleh `PeminjamanController` (paket `id.ac.uniska.pbo2.siperpus.controller`) untuk ditampilkan kepada pengguna melalui `view.tampilkanPeringatan(e.getMessage())`.

3. Kembalikan buku dengan tanggal kembali setelah jatuh tempo. Buka tab Buku, lalu jelaskan mengapa stok langsung berubah tanpa menekan tombol apa pun.
Jawaban:
Ketika buku dikembalikan melewati jatuh tempo, sistem tetap menghitung denda keterlambatan dan menambah kembali stok buku di database. Saat pengguna berpindah ke tab Buku, stok langsung terlihat berubah tanpa perlu menekan tombol refresh karena `JendelaUtama` mendaftarkan event listener `stateChanged` pada `JTabbedPane` (`halamanTabStateChanged`).
Setiap kali tab dipilih, `JendelaUtama` secara otomatis memanggil aksi refresh (`aksiSaatDibuka.get(indeks).run()`), yang untuk tab Buku menjalankan `bukuController::segarkan` sehingga data buku beserta stok terbarunya langsung dimuat ulang dari database.oading jawaban_eksperimen_praktikum_6 p14.txt…]()


[UplJAWABAN EKSPERIMEN TUGAS 2 (MODUL P14 - TRANSAKSI, LAPORAN, DAN UJI KEGUNAAN)

1. Pada halaman Laporan, isi 01/09/2026 sampai 30/09/2026 dan pilih status Terlambat. Mengapa hasilnya dapat berbeda jika dicoba pada hari lain?
Jawaban:
Karena pada `LaporanController`, filter status "Terlambat" menggunakan tanggal hari ini (`LocalDate.now()`) sebagai tanggal acuan (`acuan`). Di dalam `LaporanDaoJdbc`, query SQL memeriksa kondisi `p.tanggal_kembali IS NULL AND p.jatuh_tempo < ?` dengan parameter `acuan` tersebut.
Jika aplikasi dijalankan pada hari lain, nilai `LocalDate.now()` ikut berubah sehingga buku yang sebelumnya belum melewati jatuh tempo dapat berubah statusnya menjadi terlambat, atau sebaliknya, sehingga jumlah transaksi yang cocok pada filter "Terlambat" bisa berbeda.

2. Klik Ekspor CSV, lalu buka file di Excel. Apakah kolom Denda dapat dijumlahkan dengan rumus SUM?
Jawaban:
Ya, kolom Denda dapat langsung dijumlahkan dengan rumus `=SUM(...)` di Excel. Hal ini karena pada `TableModel` (`BarisLaporanTableModel` dan `RekapBukuTableModel`), nilai kolom Denda disimpan sebagai angka (`Long`), bukan sebagai teks terformat seperti `"Rp3.000"`.
Saat diekspor oleh `EksporCsv`, nilai yang ditulis ke file CSV adalah angka murni (misalnya `3000` atau `0`) sehingga Excel langsung mengenalinya sebagai tipe data numerik yang bisa dihitung, sedangkan format tampilan `"Rp"` hanya ditambahkan oleh `RupiahRenderer` di antarmuka tabel GUI.

3. Klik Cetak dan pilih Microsoft Print to PDF. Periksa judul dan nomor halaman pada file PDF.
Jawaban:
Saat tombol Cetak diklik dan dicetak menggunakan Microsoft Print to PDF, hasil file PDF menampilkan tabel laporan yang disesuaikan dengan lebar kertas (`JTable.PrintMode.FIT_WIDTH`).
Pada bagian atas (header) tertulis judul laporan beserta rentang tanggal yang dipilih (misalnya "Laporan Peminjaman - SiPerpus" atau "SiPerpus, Daftar Peminjaman ... sampai ..."), dan pada bagian bawah (footer) tercantum nomor halaman (format "Halaman 1", dan seterusnya jika data lebih dari satu halaman).oading jawaban_eksperimen_tugas_2.txt…]()

[jawaban_eksperimen_tugas_2.txt](https://github.com/user-attachments/files/36693253/jawaban_eksperimen_tugas_2.txt)[jawaban_eksperimen_praktikum_6 p14.txt](https://github.com/user-attachments/files/36693240/jawaban_eksperimen_praktikum_6.p14.txt)[jawaban_eksperimen_praktikum_6 p14.txt](https://github.com/user-attachments/files/36693226/jawaban_eksperimen_praktikum_6.p14.txt)[catatan_hasil_eksperimen_praktikum_6.txt](https://github.com/user-attachments/files/36579720/catatan_hasil_eksperimen_praktikum_6.txt)# pbo2-2410010059



# Tangkapan layar (screenshot) Test Results dengan 39 test lulus
<img width="629" height="232" alt="Screenshot 2026-12-22 121131" src="https://github.com/user-attachments/assets/64c2621d-cca0-484f-8279-aa0d1ebcad7b" />


# Deklarasi penggunaan AI: alat yang dipakai dan untuk keperluan apa, atau pernyataan tidak memakai AI
[deklarasi_penggunaan_ai P14.txt](https://github.com/user-attachments/files/36693237/deklarasi_penggunaan_ai.P14.txt)
DEKLARASI PENGGUNAAN KECERDASAN BUATAN (AI)

Alat AI yang Digunakan:
- Gemini (Google)

Keperluan Penggunaan:
1. Membantu menganalisis dan memperbaiki masalah konfigurasi file `config.properties` (ekstensi ganda dan perbedaan direktori kerja NetBeans dengan folder repositori).
2. Membantu menyusun dan mengintegrasikan kode `PanelLaporan.java`, `LaporanController.java`, dan `AplikasiSiPerpus.java` agar tab Laporan (Daftar Peminjaman, Rekap per Buku, filter tanggal/status, Ekspor CSV, dan Cetak) dapat berjalan.
3. Membantu membuat dan menyesuaikan unit test tambahan `LaporanTest.java` (termasuk penanganan konstruktor record `BarisLaporan` dan proxy `LaporanDao`) sehingga seluruh 39 unit test lulus tanpa error.
4. Membantu merumuskan langkah Git (staging, commit, push, serta penghapusan `config.properties` dari tracking Git menggunakan `git rm --cached` dan pembaruan `.gitignore`).
5. Membantu menyusun draf jawaban eksperimen Praktikum 6 dan Tugas 2 berdasarkan materi modul praktikum.

