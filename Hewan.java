import java.time.LocalDate; // Import kelas untuk menangani format tanggal (YYYY-MM-DD)
import java.time.Period;    // Import kelas untuk menghitung selisih waktu (untuk umur)

// Definisi kelas publik bernama Hewan. Ini adalah 'Super Class' (Induk).
// Poin Soal: c. Inheritance (Super class)
public class Hewan {
    
    // Atribut (variabel) dilindungi (protected).
    // 'protected' berarti atribut ini bisa diakses oleh kelas turunan (subclass) seperti Sapi.
    protected String kode;          // Menyimpan kode unik hewan
    protected String nama;          // Menyimpan nama hewan
    protected String jenis;         // Menyimpan jenis hewan (misal: Limosin, Simental)
    protected LocalDate tanggalLahir; // Menyimpan tanggal lahir hewan
    protected double berat;         // Menyimpan berat hewan dalam kg

    // Constructor: Method khusus yang dijalankan saat objek pertama kali dibuat.
    // Poin Soal: a. Class, Objek, dan Constructor
    public Hewan(String kode, String nama, String jenis, LocalDate tanggalLahir, double berat) {
        this.kode = kode;                 // Mengisi atribut 'kode' dengan nilai parameter 'kode'
        this.nama = nama;                 // Mengisi atribut 'nama' dengan nilai parameter 'nama'
        this.jenis = jenis;               // Mengisi atribut 'jenis' dengan nilai parameter 'jenis'
        this.tanggalLahir = tanggalLahir; // Mengisi atribut 'tanggalLahir'
        this.berat = berat;               // Mengisi atribut 'berat'
    }

    // Method untuk menghitung umur secara otomatis berdasarkan tanggal lahir.
    // Poin Soal: e. Manipulasi Method String dan Date, d. Perhitungan Matematika
    public String hitungUmur() {
        LocalDate currentDate = LocalDate.now(); // Mendapatkan tanggal hari ini (sekarang)
        
        // Menghitung selisih (periode) antara tanggal lahir dan tanggal sekarang
        Period age = Period.between(this.tanggalLahir, currentDate);
        
        // Mengembalikan hasil dalam bentuk String yang rapi (Contoh: "2 Tahun 3 Bulan 1 Hari")
        // Poin Soal: e. Manipulasi String (penggabungan string dengan +)
        return age.getYears() + " Tahun " + age.getMonths() + " Bulan " + age.getDays() + " Hari";
    }

    // --- Getter Methods (Encapsulation) ---
    // Digunakan agar kelas luar bisa mengambil nilai atribut tapi tidak bisa mengubahnya sembarangan.
    
    public String getKode() { 
        return kode; // Mengembalikan nilai kode
    }
    
    public String getNama() { 
        return nama; // Mengembalikan nilai nama
    }
    
    public String getJenis() { 
        return jenis; // Mengembalikan nilai jenis
    }
    
    public LocalDate getTanggalLahir() { 
        return tanggalLahir; // Mengembalikan objek tanggal lahir
    }
    
    public double getBerat() { 
        return berat; // Mengembalikan nilai berat
    }
}