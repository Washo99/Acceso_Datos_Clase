import java.sql.*;

public class Desconexion {
    public static void main(String[] args){
        String url = "jdbc:mysql://localhost:3307/ejercicioprueba?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "";

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(url, user, password);
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT NOW()");

            if (rs.next()) {
                System.out.println("Conexión exitosa! Fecha del servidor: " + rs.getString(1));
            }
        } catch (SQLException e) {
            System.out.println("Error en la conexión: " + e.getMessage());
            e.printStackTrace();
        } finally {

            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
            System.out.println("Conexión cerrada.");
        }
    }

}
