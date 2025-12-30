import java.sql.*; // Mengimpor library java.sql untuk koneksi database
import java.util.ArrayList; // Mengimpor ArrayList
import java.util.List; // Mengimpor List interface

// Definisi class Pakan yang mengimplementasikan OperasiData
public class Pakan implements OperasiData { // Membuka class Pakan

    private final String kodePakan; // Variabel kode pakan (immutable)
    private final String jenis; // Variabel jenis pakan (immutable)
    private final double berat; // Variabel berat pakan (immutable)

    // Constructor Pakan
    public Pakan(String kodePakan, String jenis, double berat) { // Deklarasi constructor
        this.kodePakan = kodePakan; // Set kode
        this.jenis = jenis; // Set jenis
        this.berat = berat; // Set berat
    } // Tutup constructor

    // Getter Kode
    public String getKodePakan() { // Method ambil kode
        return kodePakan; // Return kode
    } // Tutup getter

    // Getter Jenis
    public String getJenis() { // Method ambil jenis
        return jenis; // Return jenis
    } // Tutup getter

    // Getter Berat
    public double getBerat() { // Method ambil berat
        return berat; // Return berat
    } // Tutup getter

    @Override // Override simpanData
    public void simpanData() { // Method simpan
        String query = "INSERT INTO pakan (kode_pakan, jenis, berat_kg) VALUES (?, ?, ?)"; // Query Insert

        try (Connection conn = DatabaseConnection.getConnection(); // Koneksi DB
             PreparedStatement stmt = conn.prepareStatement(query)) { // Siapkan statement

            stmt.setString(1, this.kodePakan); // Set param 1
            stmt.setString(2, this.jenis); // Set param 2
            stmt.setDouble(3, this.berat); // Set param 3

            stmt.executeUpdate(); // Eksekusi
            System.out.println(">> SUKSES: Stok Pakan " + this.jenis + " berhasil ditambahkan."); // Pesan sukses

        } catch (SQLException e) { // Tangkap error
            System.out.println(">> ERROR: Gagal input pakan. " + e.getMessage()); // Pesan error
        } // Tutup catch
    } // Tutup method

    @Override // Override perbaruiData
    public void perbaruiData() { // Method update
        String query = "UPDATE pakan SET jenis=?, berat_kg=?, updated_at=CURRENT_TIMESTAMP WHERE kode_pakan=?"; // Query Update

        try (Connection conn = DatabaseConnection.getConnection(); // Koneksi DB
             PreparedStatement stmt = conn.prepareStatement(query)) { // Siapkan statement

            stmt.setString(1, this.jenis); // Set param 1
            stmt.setDouble(2, this.berat); // Set param 2
            stmt.setString(3, this.kodePakan); // Set param 3

            int rows = stmt.executeUpdate(); // Eksekusi update

            if (rows > 0) { // Jika berhasil
                System.out.println(">> SUKSES: Stok Pakan " + this.kodePakan + " berhasil diupdate."); // Sukses
            } else { // Jika gagal
                System.out.println(">> GAGAL: Kode Pakan tidak ditemukan."); // Gagal
            } // Tutup if
        } catch (SQLException e) { // Error handling
            System.out.println(">> ERROR: Gagal update pakan. " + e.getMessage()); // Pesan error
        } // Tutup catch
    } // Tutup method

    @Override // Override hapusData
    public void hapusData() { // Method hapus
        String query = "DELETE FROM pakan WHERE kode_pakan=?"; // Query Delete

        try (Connection conn = DatabaseConnection.getConnection(); // Koneksi DB
             PreparedStatement stmt = conn.prepareStatement(query)) { // Siapkan statement

            stmt.setString(1, this.kodePakan); // Set param 1
            int rows = stmt.executeUpdate(); // Eksekusi hapus

            if (rows > 0) { // Jika berhasil
                System.out.println(">> SUKSES: Data Pakan " + this.kodePakan + " berhasil dihapus."); // Sukses
            } else { // Jika gagal
                System.out.println(">> GAGAL: Kode Pakan tidak ditemukan."); // Gagal
            } // Tutup if
        } catch (SQLException e) { // Error handling
            System.out.println(">> ERROR: Gagal hapus pakan. " + e.getMessage()); // Pesan error
        } // Tutup catch
    } // Tutup method

    // Method ambil semua data
    public static List<Pakan> ambilSemuaPakan() { // Return List
        List<Pakan> daftarPakan = new ArrayList<>(); // Init list
        String query = "SELECT * FROM pakan"; // Query Select

        try (Connection conn = DatabaseConnection.getConnection(); // Koneksi
             Statement stmt = conn.createStatement(); // Statement
             ResultSet rs = stmt.executeQuery(query)) { // ResultSet

            while (rs.next()) { // Loop data
                Pakan p = new Pakan( // Buat objek
                    rs.getString("kode_pakan"), // Ambil kode
                    rs.getString("jenis"), // Ambil jenis
                    rs.getDouble("berat_kg") // Ambil berat
                ); // Selesai objek
                daftarPakan.add(p); // Add to list
            } // Tutup loop
        } catch (SQLException e) { // Error
            System.out.println(">> ERROR: Gagal ambil data. " + e.getMessage()); // Pesan error
        } // Tutup catch
        return daftarPakan; // Return result
    } // Tutup method

    // METHOD TAMPIL TABEL PROFESIONAL
    public static void lihatPakan() { // Method void
        List<Pakan> list = ambilSemuaPakan(); // Ambil data

        if (list.isEmpty()) { // Cek kosong
            System.out.println(">> INFO: Gudang pakan kosong."); // Info
            return; // Keluar
        } // Tutup if

        // Header Tabel
        System.out.println("\n+------------+----------------------+------------+"); // Garis atas
        System.out.printf("| %-10s | %-20s | %-10s |%n", "KODE", "JENIS PAKAN", "STOK (KG)"); // Judul
        System.out.println("+------------+----------------------+------------+"); // Pemisah

        // Isi Tabel
        for (Pakan p : list) { // Loop data
            System.out.printf("| %-10s | %-20s | %-10.2f |%n", // Format baris
                p.getKodePakan(), // Kode
                p.getJenis(), // Jenis
                p.getBerat() // Berat
            ); // Tutup printf
        } // Tutup loop

        // Footer Tabel
        System.out.println("+------------+----------------------+------------+"); // Garis bawah
        System.out.println("Total Item Pakan: " + list.size() + " Jenis"); // Info total
    } // Tutup method
} // Tutup class