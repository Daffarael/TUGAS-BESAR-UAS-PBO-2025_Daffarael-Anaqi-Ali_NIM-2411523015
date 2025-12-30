import java.sql.*; // Mengimpor library java.sql untuk interaksi dengan database (JDBC)
import java.time.LocalDate; // Mengimpor library LocalDate untuk tipe data tanggal
import java.util.ArrayList; // Mengimpor ArrayList untuk menampung data dinamis
import java.util.List; // Mengimpor interface List sebagai tipe data koleksi

// Definisi class Sapi yang merupakan turunan dari Hewan dan mengimplementasikan OperasiData
public class Sapi extends Hewan implements OperasiData { // Membuka definisi class Sapi

    // Constructor untuk membuat objek Sapi baru dengan data lengkap
    public Sapi(String kodeNomorSapi, String nama, String jenis, LocalDate tanggalLahir, double berat) { // Deklarasi constructor
        super(kodeNomorSapi, nama, jenis, tanggalLahir, berat); // Mengirim data ke constructor class induk (Hewan)
    } // Menutup blok constructor

    // --- IMPLEMENTASI INTERFACE OperasiData ---

    @Override // Menandakan bahwa method ini menimpa method dari interface
    public void simpanData() { // Memulai method untuk menyimpan data ke database
        String umur = this.hitungUmur(); // Menghitung umur sapi saat ini berdasarkan tanggal lahir
        // Menyiapkan query SQL untuk menyimpan data sapi baru
        String query = "INSERT INTO sapi (kode_nomor_sapi, nama, jenis, umur, berat_kg, tanggal_lahir) VALUES (?, ?, ?, ?, ?, ?)"; // Query Insert

        try (Connection conn = DatabaseConnection.getConnection(); // Membuka koneksi ke database
             PreparedStatement stmt = conn.prepareStatement(query)) { // Menyiapkan statement SQL

            stmt.setString(1, this.kode); // Mengisi parameter 1 dengan Kode Sapi
            stmt.setString(2, this.nama); // Mengisi parameter 2 dengan Nama Sapi
            stmt.setString(3, this.jenis); // Mengisi parameter 3 dengan Jenis Sapi
            stmt.setString(4, umur); // Mengisi parameter 4 dengan Umur Sapi
            stmt.setDouble(5, this.berat); // Mengisi parameter 5 dengan Berat Sapi
            stmt.setDate(6, Date.valueOf(this.tanggalLahir)); // Mengisi parameter 6 dengan Tanggal Lahir

            stmt.executeUpdate(); // Menjalankan perintah penyimpanan ke database
            System.out.println(">> SUKSES: Data Sapi " + this.nama + " berhasil disimpan."); // Menampilkan pesan sukses

        } catch (SQLException e) { // Menangkap error jika terjadi masalah database
            System.out.println(">> ERROR: Gagal menyimpan data sapi. " + e.getMessage()); // Menampilkan pesan error
        } // Menutup blok catch
    } // Menutup method simpanData

    @Override // Menandakan override method update
    public void perbaruiData() { // Memulai method untuk memperbarui data sapi
        String umur = this.hitungUmur(); // Menghitung ulang umur untuk update
        // Menyiapkan query SQL untuk update data berdasarkan kode
        String queryUpdate = "UPDATE sapi SET nama=?, jenis=?, umur=?, berat_kg=?, tanggal_lahir=?, updated_at=CURRENT_TIMESTAMP WHERE kode_nomor_sapi=?"; // Query Update

        try (Connection conn = DatabaseConnection.getConnection(); // Membuka koneksi database
             PreparedStatement stmt = conn.prepareStatement(queryUpdate)) { // Menyiapkan statement

            stmt.setString(1, this.nama); // Mengisi nama baru
            stmt.setString(2, this.jenis); // Mengisi jenis baru
            stmt.setString(3, umur); // Mengisi umur baru
            stmt.setDouble(4, this.berat); // Mengisi berat baru
            stmt.setDate(5, Date.valueOf(this.tanggalLahir)); // Mengisi tanggal lahir baru
            stmt.setString(6, this.kode); // Mengisi kode sapi sebagai kunci pencarian

            int rows = stmt.executeUpdate(); // Menjalankan update dan cek jumlah baris berubah

            if (rows > 0) { // Jika ada baris yang berubah
                System.out.println(">> SUKSES: Data Sapi " + this.kode + " berhasil diperbarui."); // Pesan sukses
            } else { // Jika tidak ada baris berubah
                System.out.println(">> GAGAL: Kode Sapi tidak ditemukan."); // Pesan gagal
            } // Menutup if-else
        } catch (SQLException e) { // Menangkap error SQL
            System.out.println(">> ERROR: Gagal update data. " + e.getMessage()); // Pesan error
        } // Menutup catch
    } // Menutup method perbaruiData

    @Override // Menandakan override method delete
    public void hapusData() { // Memulai method untuk menghapus data sapi
        String queryDelete = "DELETE FROM sapi WHERE kode_nomor_sapi = ?"; // Menyiapkan query delete

        try (Connection conn = DatabaseConnection.getConnection(); // Membuka koneksi
             PreparedStatement stmt = conn.prepareStatement(queryDelete)) { // Menyiapkan statement

            stmt.setString(1, this.kode); // Mengisi parameter kode yang akan dihapus
            int rows = stmt.executeUpdate(); // Menjalankan delete

            if (rows > 0) { // Jika berhasil menghapus
                System.out.println(">> SUKSES: Data Sapi " + this.kode + " berhasil dihapus."); // Pesan sukses
            } else { // Jika gagal
                System.out.println(">> GAGAL: Kode Sapi tidak ditemukan."); // Pesan gagal
            } // Menutup if-else
        } catch (SQLException e) { // Menangkap error SQL
            System.out.println(">> ERROR: Gagal menghapus data. " + e.getMessage()); // Pesan error
        } // Menutup catch
    } // Menutup method hapusData

    // --- FITUR BACA DATA (READ) DENGAN TABEL PROFESIONAL ---

    // Method static untuk mengambil semua data dari database ke dalam List
    public static List<Sapi> ambilSemuaSapi() { // Deklarasi method pengembalian List
        List<Sapi> daftarSapi = new ArrayList<>(); // Membuat ArrayList kosong
        String query = "SELECT * FROM sapi"; // Query Select All

        try (Connection conn = DatabaseConnection.getConnection(); // Buka koneksi
             Statement stmt = conn.createStatement(); // Buat statement
             ResultSet rs = stmt.executeQuery(query)) { // Jalankan query

            while (rs.next()) { // Loop selama ada data
                Sapi s = new Sapi( // Buat objek Sapi
                    rs.getString("kode_nomor_sapi"), // Ambil kode
                    rs.getString("nama"), // Ambil nama
                    rs.getString("jenis"), // Ambil jenis
                    rs.getDate("tanggal_lahir").toLocalDate(), // Ambil tanggal
                    rs.getDouble("berat_kg") // Ambil berat
                ); // Selesai objek
                daftarSapi.add(s); // Tambahkan ke list
            } // Tutup while
        } catch (SQLException e) { // Tangkap error
            System.out.println(">> ERROR: Gagal mengambil data. " + e.getMessage()); // Pesan error
        } // Tutup catch
        return daftarSapi; // Kembalikan list
    } // Tutup method ambilSemuaSapi

    // Method untuk menampilkan data dalam bentuk TABEL PROFESIONAL
    public static void tampilkanDaftarSapi() { // Deklarasi method void
        List<Sapi> list = ambilSemuaSapi(); // Ambil data terbaru dari database

        if (list.isEmpty()) { // Cek jika data kosong
            System.out.println(">> INFO: Belum ada data sapi yang tersimpan."); // Info kosong
            return; // Keluar method
        } // Tutup if

        // Mencetak Header Tabel dengan Garis Pembatas (+) dan (-)
        System.out.println("\n+------------+-----------------+-----------------+--------------------------------+------------+"); // Garis atas
        System.out.printf("| %-10s | %-15s | %-15s | %-30s | %-10s |%n", "KODE", "NAMA SAPI", "JENIS", "UMUR SAAT INI", "BERAT (KG)"); // Judul Kolom
        System.out.println("+------------+-----------------+-----------------+--------------------------------+------------+"); // Garis pemisah header

        // Loop untuk mencetak setiap baris data
        for (Sapi s : list) { // Loop for-each
            System.out.printf("| %-10s | %-15s | %-15s | %-30s | %-10.2f |%n", // Format baris tabel
                s.getKode(), // Data Kode
                s.getNama(), // Data Nama
                s.getJenis(), // Data Jenis
                s.hitungUmur(), // Data Umur (hasil hitung)
                s.getBerat() // Data Berat
            ); // Tutup printf
        } // Tutup loop

        // Mencetak Garis Penutup Tabel
        System.out.println("+------------+-----------------+-----------------+--------------------------------+------------+"); // Garis bawah
        System.out.println("Total Populasi: " + list.size() + " Ekor Sapi"); // Info total data
    } // Tutup method tampilkanDaftarSapi
} // Tutup class Sapi