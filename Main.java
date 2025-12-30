import java.time.LocalDate; // Mengimpor library LocalDate untuk menangani input tanggal (YYYY-MM-DD)
import java.util.Scanner; // Mengimpor library Scanner untuk membaca input dari keyboard user

// Definisi class Main sebagai gerbang utama aplikasi berjalan
public class Main { // Memulai blok class Main

    // Membuat objek Scanner secara static agar bisa digunakan di semua method dalam class ini
    static Scanner scanner = new Scanner(System.in); // Inisialisasi Scanner dengan input stream System.in

    // Method main: Method yang pertama kali dieksekusi oleh Java
    public static void main(String[] args) { // Deklarasi method main standard Java
        // Memulai perulangan tak terbatas (infinite loop) untuk Menu Utama
        while (true) { // Loop akan terus berjalan sampai perintah 'return' atau 'exit' dijalankan
            // --- TAMPILAN MENU UTAMA (HOME) YANG RAPI ---
            System.out.println("\n=========================================="); // Mencetak garis pembatas atas
            System.out.println("   SISTEM MANAJEMEN PT GHAFFAR FARM       "); // Mencetak judul aplikasi
            System.out.println("=========================================="); // Mencetak garis pembatas bawah judul
            System.out.println(" [1] Kelola Data Sapi (Ternak)"); // Menampilkan pilihan menu 1: Ke Sub-menu Sapi
            System.out.println(" [2] Kelola Gudang Pakan"); // Menampilkan pilihan menu 2: Ke Sub-menu Pakan
            System.out.println(" [3] Layanan Kesehatan (Dokter)"); // Menampilkan pilihan menu 3: Ke Sub-menu Kesehatan
            System.out.println(" [4] Keluar Aplikasi"); // Menampilkan pilihan menu 4: Keluar program
            System.out.println("=========================================="); // Mencetak garis penutup menu
            System.out.print(">>> Pilih Menu Utama (1-4): "); // Mencetak prompt input tanpa baris baru

            int pilihan; // Mendeklarasikan variabel pilihan
            try { // Memulai blok try untuk menangani potensi error input
                pilihan = scanner.nextInt(); // Membaca input angka integer dari user
            } catch (Exception e) { // Menangkap error jika user menginput bukan angka
                System.out.println(">> Input harus angka!"); // Memberikan pesan peringatan ke user
                scanner.nextLine(); // Membersihkan buffer scanner yang error agar tidak looping
                continue; // Melanjutkan ke iterasi loop berikutnya (kembali ke awal while)
            } // Menutup blok catch
            scanner.nextLine(); // Membersihkan sisa karakter 'newline' (enter) dari buffer scanner

            // Struktur percabangan switch untuk mengarahkan ke sub-menu yang dipilih
            switch (pilihan) { // Mengecek nilai variabel 'pilihan'
                case 1: // Jika user memilih 1
                    menuKelolaSapi(); // Memanggil method static menuKelolaSapi()
                    break; // Keluar dari switch
                case 2: // Jika user memilih 2
                    menuKelolaPakan(); // Memanggil method static menuKelolaPakan()
                    break; // Keluar dari switch
                case 3: // Jika user memilih 3
                    menuKelolaKesehatan(); // Memanggil method static menuKelolaKesehatan()
                    break; // Keluar dari switch
                case 4: // Jika user memilih 4
                    System.out.println("Terima kasih. Sampai jumpa!"); // Menampilkan pesan perpisahan
                    return; // Menghentikan method main, yang berarti program berhenti total
                default: // Jika user memilih angka selain 1-4
                    System.out.println(">> Pilihan tidak valid!"); // Menampilkan pesan error
            } // Menutup blok switch
        } // Menutup blok while (Loop Menu Utama)
    } // Menutup method main

    // ========================================================================
    //                         SUB-MENU 1: KELOLA SAPI
    // ========================================================================
    // Method private untuk menangani semua operasi terkait Sapi
    private static void menuKelolaSapi() { // Deklarasi method
        while (true) { // Loop sub-menu agar user tetap di sini sampai memilih 'Kembali'
            System.out.println("\n------------------------------------------"); // Garis pembatas
            System.out.println("      MENU PENGELOLAAN DATA SAPI          "); // Judul Sub-menu
            System.out.println("------------------------------------------"); // Garis pembatas
            System.out.println(" 1. Input Sapi Baru"); // Opsi 1: Tambah data
            System.out.println(" 2. Lihat Daftar Sapi"); // Opsi 2: Lihat data
            System.out.println(" 3. Update Data Sapi"); // Opsi 3: Edit data
            System.out.println(" 4. Hapus Data Sapi"); // Opsi 4: Hapus data
            System.out.println(" 0. Kembali ke Menu Utama"); // Opsi 0: Balik ke home
            System.out.println("------------------------------------------"); // Garis penutup
            System.out.print(">>> Pilih Aksi (0-4): "); // Prompt input

            int aksi = scanner.nextInt(); // Membaca input angka
            scanner.nextLine(); // Membersihkan buffer enter

            if (aksi == 0) { // Jika user memilih 0
                System.out.println("Kembali ke menu utama..."); // Pesan kembali
                break; // Menghentikan loop sub-menu, otomatis kembali ke loop Menu Utama
            } // Menutup if

            switch (aksi) { // Percabangan untuk aksi sapi
                case 1: // INPUT SAPI
                    System.out.println("\n--- Tambah Sapi ---"); // Judul aksi
                    System.out.print("Masukkan Kode Nomor Sapi: "); // Prompt kode
                    String kode = scanner.nextLine(); // Baca kode
                    System.out.print("Masukkan Nama Sapi: "); // Prompt nama
                    String nama = scanner.nextLine(); // Baca nama
                    System.out.print("Masukkan Jenis Sapi: "); // Prompt jenis
                    String jenis = scanner.nextLine(); // Baca jenis
                    System.out.print("Masukkan Tanggal Lahir (YYYY-MM-DD): "); // Prompt tanggal
                    String tglStr = scanner.nextLine(); // Baca tanggal string
                    LocalDate tgl = LocalDate.parse(tglStr); // Konversi string ke LocalDate
                    System.out.print("Masukkan Berat Sapi (kg): "); // Prompt berat
                    double berat = scanner.nextDouble(); // Baca berat (double)

                    // Membuat objek Sapi baru dan langsung memanggil method simpanData()
                    new Sapi(kode, nama, jenis, tgl, berat).simpanData(); // Eksekusi simpan
                    break; // Keluar switch

                case 2: // LIHAT SAPI
                    // Memanggil method static tampilkanDaftarSapi() dari class Sapi
                    Sapi.tampilkanDaftarSapi(); // Eksekusi tampil data
                    break; // Keluar switch

                case 3: // UPDATE SAPI
                    System.out.println("\n--- Update Sapi ---"); // Judul aksi
                    System.out.print("Masukkan Kode Nomor Sapi yang akan diperbarui: "); // Prompt kode target
                    String kodeUpd = scanner.nextLine(); // Baca kode
                    System.out.print("Masukkan Nama Baru: "); // Prompt nama baru
                    String namaUpd = scanner.nextLine(); // Baca nama baru
                    System.out.print("Masukkan Jenis Baru: "); // Prompt jenis baru
                    String jenisUpd = scanner.nextLine(); // Baca jenis baru
                    System.out.print("Masukkan Tanggal Lahir Baru (YYYY-MM-DD): "); // Prompt tanggal baru
                    String tglUpdStr = scanner.nextLine(); // Baca tanggal baru string
                    LocalDate tglUpd = LocalDate.parse(tglUpdStr); // Konversi ke LocalDate
                    System.out.print("Masukkan Berat Baru (kg): "); // Prompt berat baru
                    double beratUpd = scanner.nextDouble(); // Baca berat baru

                    // Membuat objek Sapi sementara dan memanggil method perbaruiData()
                    new Sapi(kodeUpd, namaUpd, jenisUpd, tglUpd, beratUpd).perbaruiData(); // Eksekusi update
                    break; // Keluar switch

                case 4: // HAPUS SAPI
                    System.out.println("\n--- Hapus Sapi ---"); // Judul aksi
                    System.out.print("Masukkan Kode Nomor Sapi yang akan dihapus: "); // Prompt kode target
                    String kodeDel = scanner.nextLine(); // Baca kode
                    // Membuat objek Sapi (hanya butuh kode) dan memanggil hapusData()
                    new Sapi(kodeDel, null, null, LocalDate.now(), 0).hapusData(); // Eksekusi hapus
                    break; // Keluar switch

                default: // Jika pilihan salah
                    System.out.println("Pilihan tidak valid."); // Pesan error
            } // Menutup switch
        } // Menutup loop while sub-menu sapi
    } // Menutup method menuKelolaSapi

    // ========================================================================
    //                         SUB-MENU 2: KELOLA PAKAN
    // ========================================================================
    // Method private untuk menangani semua operasi terkait Pakan
    private static void menuKelolaPakan() { // Deklarasi method
        while (true) { // Loop sub-menu pakan
            System.out.println("\n------------------------------------------"); // Garis pembatas
            System.out.println("      MENU PENGELOLAAN STOK PAKAN         "); // Judul Sub-menu
            System.out.println("------------------------------------------"); // Garis pembatas
            System.out.println(" 1. Tambah Stok Pakan"); // Opsi 1
            System.out.println(" 2. Cek Stok Pakan"); // Opsi 2
            System.out.println(" 3. Update Stok Pakan"); // Opsi 3
            System.out.println(" 4. Hapus Data Pakan"); // Opsi 4
            System.out.println(" 0. Kembali ke Menu Utama"); // Opsi 0
            System.out.println("------------------------------------------"); // Garis penutup
            System.out.print(">>> Pilih Aksi (0-4): "); // Prompt input

            int aksi = scanner.nextInt(); // Baca input angka
            scanner.nextLine(); // Bersihkan buffer enter

            if (aksi == 0) { // Jika pilih 0
                System.out.println("Kembali..."); // Pesan kembali
                break; // Keluar loop sub-menu
            } // Menutup if

            switch (aksi) { // Percabangan aksi pakan
                case 1: // INPUT PAKAN
                    System.out.println("\n--- Tambah Pakan ---"); // Judul
                    System.out.print("Masukkan Kode Pakan: "); // Prompt kode
                    String kode = scanner.nextLine(); // Baca kode
                    System.out.print("Masukkan Jenis Pakan: "); // Prompt jenis
                    String jenis = scanner.nextLine(); // Baca jenis
                    System.out.print("Masukkan Berat Pakan (kg): "); // Prompt berat
                    double berat = scanner.nextDouble(); // Baca berat

                    // Membuat objek Pakan dan simpan
                    new Pakan(kode, jenis, berat).simpanData(); // Eksekusi simpan
                    break; // Keluar switch

                case 2: // LIHAT PAKAN
                    // Memanggil method static lihatPakan() dari class Pakan
                    Pakan.lihatPakan(); // Eksekusi lihat data
                    break; // Keluar switch

                case 3: // UPDATE PAKAN
                    System.out.println("\n--- Update Pakan ---"); // Judul
                    System.out.print("Masukkan Kode Pakan yang akan diperbarui: "); // Prompt kode target
                    String kodeUpd = scanner.nextLine(); // Baca kode
                    System.out.print("Masukkan Jenis Baru Pakan: "); // Prompt jenis baru
                    String jenisUpd = scanner.nextLine(); // Baca jenis baru
                    System.out.print("Masukkan Berat Baru Pakan (kg): "); // Prompt berat baru
                    double beratUpd = scanner.nextDouble(); // Baca berat baru

                    // Membuat objek Pakan dan update
                    new Pakan(kodeUpd, jenisUpd, beratUpd).perbaruiData(); // Eksekusi update
                    break; // Keluar switch

                case 4: // HAPUS PAKAN
                    System.out.println("\n--- Hapus Pakan ---"); // Judul
                    System.out.print("Masukkan Kode Pakan yang akan dihapus: "); // Prompt kode target
                    String kodeDel = scanner.nextLine(); // Baca kode
                    // Membuat objek Pakan dan hapus
                    new Pakan(kodeDel, null, 0).hapusData(); // Eksekusi hapus
                    break; // Keluar switch

                default: // Jika salah pilih
                    System.out.println("Pilihan tidak valid."); // Pesan error
            } // Menutup switch
        } // Menutup loop while sub-menu pakan
    } // Menutup method menuKelolaPakan

    // ========================================================================
    //                       SUB-MENU 3: LAYANAN KESEHATAN
    // ========================================================================
    // Method private untuk menangani semua operasi terkait Kesehatan
    private static void menuKelolaKesehatan() { // Deklarasi method
        while (true) { // Loop sub-menu kesehatan
            System.out.println("\n------------------------------------------"); // Garis pembatas
            System.out.println("    MENU PEMANTAUAN KESEHATAN TERNAK      "); // Judul Sub-menu
            System.out.println("------------------------------------------"); // Garis pembatas
            System.out.println(" 1. Catat Pemeriksaan Baru"); // Opsi 1
            System.out.println(" 2. Lihat Riwayat Pemeriksaan"); // Opsi 2
            System.out.println(" 3. Update Data Pemeriksaan"); // Opsi 3
            System.out.println(" 4. Hapus Data Pemeriksaan"); // Opsi 4
            System.out.println(" 0. Kembali ke Menu Utama"); // Opsi 0
            System.out.println("------------------------------------------"); // Garis penutup
            System.out.print(">>> Pilih Aksi (0-4): "); // Prompt input

            int aksi = scanner.nextInt(); // Baca input angka
            scanner.nextLine(); // Bersihkan buffer enter

            if (aksi == 0) { // Jika pilih 0
                System.out.println("Kembali..."); // Pesan kembali
                break; // Keluar loop sub-menu
            } // Menutup if

            switch (aksi) { // Percabangan aksi kesehatan
                case 1: // INPUT KESEHATAN
                    System.out.println("\n--- Tambah Pemantauan Kesehatan ---"); // Judul
                    System.out.print("Masukkan Kode Nomor Pemeriksaan: "); // Prompt kode periksa
                    String kode = scanner.nextLine(); // Baca kode periksa
                    System.out.print("Masukkan Kode Nomor Sapi: "); // Prompt kode sapi
                    String kodeSapi = scanner.nextLine(); // Baca kode sapi
                    System.out.print("Tanggal Pemeriksaan (YYYY-MM-DD): "); // Prompt tanggal
                    String tglStr = scanner.nextLine(); // Baca tanggal string
                    LocalDate tgl = LocalDate.parse(tglStr); // Konversi ke LocalDate
                    System.out.print("Masukkan Hasil Pemeriksaan: "); // Prompt hasil
                    String hasil = scanner.nextLine(); // Baca hasil
                    System.out.print("Masukkan Tindakan: "); // Prompt tindakan
                    String tindakan = scanner.nextLine(); // Baca tindakan

                    // Membuat objek PemantauanKesehatanSapi dan simpan
                    new PemantauanKesehatanSapi(kode, kodeSapi, tgl, hasil, tindakan).simpanData(); // Eksekusi simpan
                    break; // Keluar switch

                case 2: // LIHAT KESEHATAN
                    // Memanggil method static lihatPemantauan()
                    PemantauanKesehatanSapi.lihatPemantauan(); // Eksekusi lihat data
                    break; // Keluar switch

                case 3: // UPDATE KESEHATAN
                    System.out.println("\n--- Update Pemantauan Kesehatan ---"); // Judul
                    System.out.print("Masukkan Kode Nomor Pemeriksaan yang akan diperbarui: "); // Prompt target
                    String kodeUpd = scanner.nextLine(); // Baca kode
                    System.out.print("Masukkan Hasil Pemeriksaan Baru: "); // Prompt hasil baru
                    String hasilUpd = scanner.nextLine(); // Baca hasil baru
                    System.out.print("Masukkan Tindakan Baru: "); // Prompt tindakan baru
                    String tindakanUpd = scanner.nextLine(); // Baca tindakan baru

                    // Membuat objek PemantauanKesehatanSapi dan update
                    new PemantauanKesehatanSapi(kodeUpd, hasilUpd, tindakanUpd).perbaruiData(); // Eksekusi update
                    break; // Keluar switch

                case 4: // HAPUS KESEHATAN
                    System.out.println("\n--- Hapus Pemantauan Kesehatan ---"); // Judul
                    System.out.print("Masukkan Kode Nomor Pemeriksaan yang akan dihapus: "); // Prompt target
                    String kodeDel = scanner.nextLine(); // Baca kode
                    // Membuat objek PemantauanKesehatanSapi dan hapus
                    new PemantauanKesehatanSapi(kodeDel).hapusData(); // Eksekusi hapus
                    break; // Keluar switch

                default: // Jika salah pilih
                    System.out.println("Pilihan tidak valid."); // Pesan error
            } // Menutup switch
        } // Menutup loop while sub-menu kesehatan
    } // Menutup method menuKelolaKesehatan
} // Menutup class Main