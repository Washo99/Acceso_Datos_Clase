import java.io.*;
import java.sql.*;
import java.util.*;
import javax.xml.parsers.*;
import org.json.*;
import org.w3c.dom.*;

public class ConexionMultifuente {

    static final String URL = "jdbc:postgresql://localhost:5432/";
    static final String DB_NAME = "multifuente";
    static final String USER = "postgres";
    static final String PASS = "1234";

    public static void main(String[] args) {
        try {
            crearBaseDeDatos();
            Connection conn = DriverManager.getConnection(URL + DB_NAME, USER, PASS);
            crearTablas(conn);

            int empleados = 0, correos = 0, telefonos = 0;

            empleados += leerJSON(conn, "empleados.json", "Empresa JSON");
            empleados += leerXML(conn, "empleados.xml", "Empresa XML");

            correos = contar(conn, "correo");
            telefonos = contar(conn, "telefono");

            System.out.println("\n--- RESUMEN ---");
            System.out.println("Empleados insertados: " + empleados);
            System.out.println("Correos insertados: " + correos);
            System.out.println("Teléfonos insertados: " + telefonos);

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Crea la base de datos si no existe
    static void crearBaseDeDatos() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            Statement st = conn.createStatement();
            st.executeUpdate("DROP DATABASE IF EXISTS " + DB_NAME);
            st.executeUpdate("CREATE DATABASE " + DB_NAME);
            System.out.println("Base de datos creada: " + DB_NAME);
        }
    }

    // Crea las tablas
    static void crearTablas(Connection conn) throws SQLException {
        Statement st = conn.createStatement();

        st.executeUpdate("""
            CREATE TABLE EMPRESA (
              id_empresa SERIAL PRIMARY KEY,
              nombre VARCHAR(50)
            );
        """);

        st.executeUpdate("""
            CREATE TABLE EMPLEADO (
              id_empleado SERIAL PRIMARY KEY,
              nombre VARCHAR(50),
              apellido VARCHAR(50),
              dni VARCHAR(20),
              id_empresa INT REFERENCES EMPRESA(id_empresa)
            );
        """);

        st.executeUpdate("""
            CREATE TABLE CORREO (
              id_correo SERIAL PRIMARY KEY,
              correo VARCHAR(100),
              id_empleado INT REFERENCES EMPLEADO(id_empleado)
            );
        """);

        st.executeUpdate("""
            CREATE TABLE TELEFONO (
              id_telefono SERIAL PRIMARY KEY,
              telefono VARCHAR(20),
              id_empleado INT REFERENCES EMPLEADO(id_empleado)
            );
        """);

        System.out.println("Tablas creadas correctamente.");
    }

    // Lee empleados desde JSON
    static int leerJSON(Connection conn, String ruta, String nombreEmpresa) throws Exception {
        int count = 0;
        String contenido = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(ruta)));
        JSONArray empleados = new JSONArray(contenido);

        int idEmpresa = insertarEmpresa(conn, nombreEmpresa);

        for (int i = 0; i < empleados.length(); i++) {
            JSONObject e = empleados.getJSONObject(i);
            int idEmpleado = insertarEmpleado(conn, e.getString("nombre"), e.getString("apellido"), e.getString("dni"), idEmpresa);

            JSONArray correos = e.getJSONArray("correos");
            for (int j = 0; j < correos.length(); j++)
                insertarCorreo(conn, correos.getString(j), idEmpleado);

            JSONArray telefonos = e.getJSONArray("telefonos");
            for (int j = 0; j < telefonos.length(); j++)
                insertarTelefono(conn, telefonos.getString(j), idEmpleado);

            count++;
        }

        System.out.println("Insertados " + count + " empleados desde JSON (" + nombreEmpresa + ")");
        return count;
    }

    // Lee empleados desde XML
    static int leerXML(Connection conn, String ruta, String nombreEmpresa) throws Exception {
        int count = 0;
        int idEmpresa = insertarEmpresa(conn, nombreEmpresa);

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new File(ruta));
        NodeList lista = doc.getElementsByTagName("empleado");

        for (int i = 0; i < lista.getLength(); i++) {
            Element emp = (Element) lista.item(i);
            String nombre = emp.getElementsByTagName("nombre").item(0).getTextContent();
            String apellido = emp.getElementsByTagName("apellido").item(0).getTextContent();
            String dni = emp.getElementsByTagName("dni").item(0).getTextContent();

            int idEmpleado = insertarEmpleado(conn, nombre, apellido, dni, idEmpresa);

            NodeList correos = emp.getElementsByTagName("correo");
            for (int j = 0; j < correos.getLength(); j++)
                insertarCorreo(conn, correos.item(j).getTextContent(), idEmpleado);

            NodeList telefonos = emp.getElementsByTagName("telefono");
            for (int j = 0; j < telefonos.getLength(); j++)
                insertarTelefono(conn, telefonos.item(j).getTextContent(), idEmpleado);

            count++;
        }

        System.out.println("Insertados " + count + " empleados desde XML (" + nombreEmpresa + ")");
        return count;
    }

    // Métodos auxiliares de inserción
    static int insertarEmpresa(Connection conn, String nombre) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO EMPRESA(nombre) VALUES (?) RETURNING id_empresa");
        ps.setString(1, nombre);
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }

    static int insertarEmpleado(Connection conn, String nombre, String apellido, String dni, int idEmpresa) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO EMPLEADO(nombre, apellido, dni, id_empresa) VALUES (?, ?, ?, ?) RETURNING id_empleado");
        ps.setString(1, nombre);
        ps.setString(2, apellido);
        ps.setString(3, dni);
        ps.setInt(4, idEmpresa);
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }

    static void insertarCorreo(Connection conn, String correo, int idEmpleado) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO CORREO(correo, id_empleado) VALUES (?, ?)");
        ps.setString(1, correo);
        ps.setInt(2, idEmpleado);
        ps.executeUpdate();
    }

    static void insertarTelefono(Connection conn, String telefono, int idEmpleado) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO TELEFONO(telefono, id_empleado) VALUES (?, ?)");
        ps.setString(1, telefono);
        ps.setInt(2, idEmpleado);
        ps.executeUpdate();
    }

    static int contar(Connection conn, String tabla) throws SQLException {
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + tabla);
        rs.next();
        return rs.getInt(1);
    }
}
