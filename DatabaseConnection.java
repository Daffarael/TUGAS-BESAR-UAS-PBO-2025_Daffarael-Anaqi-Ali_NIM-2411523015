import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/ghaffar_farm_bersaudara";  // URL ke database
    private static final String USER = "root";  // Username untuk koneksi
    private static final String PASSWORD = "";  // Password untuk koneksi

    // Mengembalikan objek Connection yang digunakan untuk berinteraksi dengan database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
