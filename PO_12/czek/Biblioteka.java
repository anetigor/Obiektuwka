import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Biblioteka {

    public static void main(String[] args) {
        String url = "jdbc:h2:mem:biblioteka";

        try (Connection conn = DriverManager.getConnection(url)) {
            // 1. Wypisanie nazwy bazy z metadanych
            String nazwaBazy = conn.getMetaData().getDatabaseProductName();
            System.out.println("Połączono z bazą " + nazwaBazy);

            // 2. Utworzenie tabeli za pomocą Statement
            String createTableSql = "CREATE TABLE ksiazki ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "tytul VARCHAR(200) NOT NULL, "
                    + "rok INT"
                    + ")";
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(createTableSql);
            }

            // 3. Dodanie trzech książek za pomocą PreparedStatement w pętli
            String[] tytuly = {"Lalka", "Quo vadis", "Pan Tadeusz"};
            int[] lata = {1890, 1896, 1834};

            String insertSql = "INSERT INTO ksiazki (tytul, rok) VALUES (?, ?)";
            int dodano = 0;

            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                for (int i = 0; i < tytuly.length; i++) {
                    pstmt.setString(1, tytuly[i]);
                    pstmt.setInt(2, lata[i]);
                    dodano += pstmt.executeUpdate();
                }
            }
            System.out.println("Dodano książek: " + dodano);

            // 4. Odczyt i wypisanie książek posortowanych rosnąco według roku
            String selectSql = "SELECT id, tytul, rok FROM ksiazki ORDER BY rok";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectSql)) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String tytul = rs.getString("tytul");
                    int rok = rs.getInt("rok");
                    System.out.printf("%d. %s (%d)%n", id, tytul, rok);
                }
            }

        } catch (SQLException e) {
            System.err.println("Błąd bazy danych: " + e.getMessage());
        }
    }
}