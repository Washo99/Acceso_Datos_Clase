import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConexionBBDD {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3307/ejercicioprueba?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {

            // Ejemplo: ejecutar una consulta simple
            ResultSet rs = stmt.executeQuery("SELECT NOW()");
            if (rs.next()) {
                System.out.println(" Conexión exitosa! Fecha del servidor: " + rs.getString(1));
            }
        } catch (Exception e) {
            System.out.println(" Error en la conexión: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
