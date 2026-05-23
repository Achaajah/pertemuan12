package konekdata;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {

    private static Connection koneksi;

    public static Connection getKoneksi() {

        try {

            String url = "jdbc:mysql://localhost:3306/db_praktikum12";
            String user = "root";
            String password = "";

            koneksi = DriverManager.getConnection(url, user, password);

            System.out.println("Koneksi Berhasil");

        } catch (SQLException e) {

            System.out.println("Koneksi Gagal : " + e.getMessage());

        }

        return koneksi;
    }
}