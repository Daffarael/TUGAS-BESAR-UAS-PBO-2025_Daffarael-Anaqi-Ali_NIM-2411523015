import java.sql.*; // Import library SQL
import java.time.LocalDate; // Import library Tanggal
import java.util.ArrayList; // Import ArrayList
import java.util.List; // Import List

// Class PemantauanKesehatanSapi implementasi OperasiData
public class PemantauanKesehatanSapi implements OperasiData { // Definisi Class

    private final String kodePemeriksaan; // Var Kode Periksa
    private String kodeNomorSapi; // Var Kode Sapi
    private LocalDate tanggalPemeriksaan; // Var Tanggal
    private String hasilPemeriksaan; // Var Hasil
    private String tindakan; // Var Tindakan

    // Constructor Input Baru
    public PemantauanKesehatanSapi(String kodePemeriksaan, String kodeNomorSapi, LocalDate tanggalPemeriksaan, String hasilPemeriksaan, String tindakan) { // Params lengkap
        this.kodePemeriksaan = kodePemeriksaan; // Set Kode Periksa
        this.kodeNomorSapi = kodeNomorSapi; // Set Kode Sapi
        this.tanggalPemeriksaan = tanggalPemeriksaan; // Set Tanggal
        this.hasilPemeriksaan = hasilPemeriksaan; // Set Hasil
        this.tindakan = tindakan; // Set Tindakan
    } // Tutup Constructor

    // Constructor Update
    public PemantauanKesehatanSapi(String kodePemeriksaan, String hasilPemeriksaan, String tindakan) { // Params update
        this.kodePemeriksaan = kodePemeriksaan; // Set Kode
        this.hasilPemeriksaan = hasilPemeriksaan; // Set Hasil Baru
        this.tindakan = tindakan; // Set Tindakan Baru
    } // Tutup Constructor

    // Constructor Hapus
    public PemantauanKesehatanSapi(String kodePemeriksaan) { // Param hapus
        this.kodePemeriksaan = kodePemeriksaan; // Set Kode
    } // Tutup Constructor

    // Getter Methods
    public String getKodePemeriksaan() { return kodePemeriksaan; } // Get Kode Periksa
    public String getKodeNomorSapi() { return kodeNomorSapi; } // Get Kode Sapi
    public LocalDate getTanggalPemeriksaan() { return tanggalPemeriksaan; } // Get Tanggal
    public String getHasilPemeriksaan() { return hasilPemeriksaan; } // Get Hasil
    public String getTindakan() { return tindakan; } // Get Tindakan

    // Method Validasi Sapi Ada
    private boolean cekApakahSapiAda(String kode) { // Cek kode sapi
        String query = "SELECT count(*) FROM sapi WHERE kode_nomor_sapi=?"; // Query count
        try (Connection conn = DatabaseConnection.getConnection(); // Koneksi
             PreparedStatement stmt = conn.prepareStatement(query)) { // Statement
            stmt.setString(1, kode); // Set param
            ResultSet rs = stmt.executeQuery(); // Eksekusi
            if (rs.next()) return rs.getInt(1) > 0; // Return true if > 0
        } catch (SQLException e) { // Catch error
            System.out.println("Error cek sapi: " + e.getMessage()); // Print error
        } // Tutup catch
        return false; // Default false
    } // Tutup method

    @Override // Override simpan
    public void simpanData() { // Method simpan
        if (!cekApakahSapiAda(this.kodeNomorSapi)) { // Cek validasi
            System.out.println(">> GAGAL: Kode Sapi " + this.kodeNomorSapi + " tidak terdaftar."); // Gagal
            return; // Batal simpan
        } // Tutup if

        String query = "INSERT INTO pemantauan_kesehatan_sapi (kode_nomor_pemeriksaan, kode_nomor_sapi, tanggal_pemeriksaan, hasil_pemeriksaan, tindakan) VALUES (?, ?, ?, ?, ?)"; // Query insert

        try (Connection conn = DatabaseConnection.getConnection(); // Koneksi
             PreparedStatement stmt = conn.prepareStatement(query)) { // Statement
            stmt.setString(1, this.kodePemeriksaan); // Param 1
            stmt.setString(2, this.kodeNomorSapi); // Param 2
            stmt.setDate(3, Date.valueOf(this.tanggalPemeriksaan)); // Param 3
            stmt.setString(4, this.hasilPemeriksaan); // Param 4
            stmt.setString(5, this.tindakan); // Param 5
            stmt.executeUpdate(); // Eksekusi
            System.out.println(">> SUKSES: Data Pemeriksaan " + this.kodePemeriksaan + " disimpan."); // Sukses
        } catch (SQLException e) { // Catch
            System.out.println("Error simpan: " + e.getMessage()); // Error
        } // Tutup catch
    } // Tutup method

    @Override // Override update
    public void perbaruiData() { // Method update
        String query = "UPDATE pemantauan_kesehatan_sapi SET hasil_pemeriksaan=?, tindakan=?, updated_at=CURRENT_TIMESTAMP WHERE kode_nomor_pemeriksaan=?"; // Query update

        try (Connection conn = DatabaseConnection.getConnection(); // Koneksi
             PreparedStatement stmt = conn.prepareStatement(query)) { // Statement
            stmt.setString(1, this.hasilPemeriksaan); // Param 1
            stmt.setString(2, this.tindakan); // Param 2
            stmt.setString(3, this.kodePemeriksaan); // Param 3
            int rows = stmt.executeUpdate(); // Eksekusi
            if (rows > 0) System.out.println(">> SUKSES: Data diupdate."); // Sukses
            else System.out.println(">> GAGAL: Kode Pemeriksaan tidak ditemukan."); // Gagal
        } catch (SQLException e) { // Catch
            System.out.println("Error update: " + e.getMessage()); // Error
        } // Tutup catch
    } // Tutup method

    @Override // Override hapus
    public void hapusData() { // Method hapus
        String query = "DELETE FROM pemantauan_kesehatan_sapi WHERE kode_nomor_pemeriksaan=?"; // Query delete
        try (Connection conn = DatabaseConnection.getConnection(); // Koneksi
             PreparedStatement stmt = conn.prepareStatement(query)) { // Statement
            stmt.setString(1, this.kodePemeriksaan); // Param 1
            int rows = stmt.executeUpdate(); // Eksekusi
            if (rows > 0) System.out.println(">> SUKSES: Data dihapus."); // Sukses
            else System.out.println(">> GAGAL: Data tidak ditemukan."); // Gagal
        } catch (SQLException e) { // Catch
            System.out.println("Error hapus: " + e.getMessage()); // Error
        } // Tutup catch
    } // Tutup method

    // Method Ambil Semua Data
    public static List<PemantauanKesehatanSapi> ambilSemuaPemantauan() { // Return List
        List<PemantauanKesehatanSapi> list = new ArrayList<>(); // Init list
        String query = "SELECT * FROM pemantauan_kesehatan_sapi"; // Query select
        try (Connection conn = DatabaseConnection.getConnection(); // Koneksi
             Statement stmt = conn.createStatement(); // Statement
             ResultSet rs = stmt.executeQuery(query)) { // Eksekusi
            while (rs.next()) { // Loop
                PemantauanKesehatanSapi p = new PemantauanKesehatanSapi( // Objek
                    rs.getString("kode_nomor_pemeriksaan"), // Kode
                    rs.getString("kode_nomor_sapi"), // Sapi
                    rs.getDate("tanggal_pemeriksaan").toLocalDate(), // Tgl
                    rs.getString("hasil_pemeriksaan"), // Hasil
                    rs.getString("tindakan") // Tindakan
                ); // End objek
                list.add(p); // Add list
            } // End while
        } catch (SQLException e) { // Catch
            System.out.println("Error ambil data: " + e.getMessage()); // Error
        } // End catch
        return list; // Return
    } // End method

    // METHOD TAMPIL TABEL PROFESIONAL
    public static void lihatPemantauan() { // Method void
        List<PemantauanKesehatanSapi> list = ambilSemuaPemantauan(); // Get data

        if (list.isEmpty()) { // Cek kosong
            System.out.println(">> INFO: Tidak ada riwayat pemeriksaan."); // Info
            return; // Keluar
        } // End if

        // Header Tabel
        System.out.println("\n+--------------+------------+--------------+----------------------+----------------------+"); // Top
        System.out.printf("| %-12s | %-10s | %-12s | %-20s | %-20s |%n", "KODE PERIKSA", "KODE SAPI", "TANGGAL", "DIAGNOSA/HASIL", "TINDAKAN"); // Columns
        System.out.println("+--------------+------------+--------------+----------------------+----------------------+"); // Mid

        // Isi Tabel
        for (PemantauanKesehatanSapi p : list) { // Loop
            System.out.printf("| %-12s | %-10s | %-12s | %-20s | %-20s |%n", // Format
                p.getKodePemeriksaan(), // Kode
                p.getKodeNomorSapi(), // Sapi
                p.getTanggalPemeriksaan(), // Tgl
                p.getHasilPemeriksaan(), // Hasil
                p.getTindakan() // Tindakan
            ); // End printf
        } // End loop

        // Footer Tabel
        System.out.println("+--------------+------------+--------------+----------------------+----------------------+"); // Bottom
        System.out.println("Total Riwayat: " + list.size() + " Data Pemeriksaan"); // Total
    } // End method
} // End Class