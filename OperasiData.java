// Definisi Interface bernama OperasiData.
// Interface adalah 'kontrak' yang berisi method kosong yang WAJIB diisi oleh kelas yang memakainya.
// Poin Soal: b. Interface dan Implementasi

public interface OperasiData {
    
    // Method abstrak untuk menyimpan data. 
    // Tidak ada kodingan isinya di sini, isinya nanti dibuat di class Sapi.
    void simpanData(); 
    
    // Method abstrak untuk memperbarui data.
    void perbaruiData();
    
    // Method abstrak untuk menghapus data.
    void hapusData();
}