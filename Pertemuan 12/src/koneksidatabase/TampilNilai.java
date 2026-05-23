package koneksidatabase;

import java.sql.*;
public class TampilNilai {
public static void main(String[] args) throws SQLException {
// Cek koneksi dulu
if (!ValidasiKoneksi.cekKoneksi()) {
System.out.println("Program dihentikan.");
return;
}
Connection conn = koneksi.getConnection();
Statement st = conn.createStatement();

// Tampilkan semua data nilai
System.out.println("\n===== DATA NILAI MAHASISWA =====");
ResultSet rs = st.executeQuery("SELECT * FROM nilai");
while (rs.next()) {

System.out.println(
"ID: " + rs.getInt("id") +
" | NIM: " + rs.getString("nim") +
" | Matkul: " + rs.getString("mata_kuliah") +
" | Nilai: " + rs.getInt("nilai")
);
}
conn.close();
}
}