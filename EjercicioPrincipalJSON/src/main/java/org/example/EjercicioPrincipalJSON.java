package org.example;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.*;
import java.lang.reflect.Type;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EjercicioPrincipalJSON {

    // Clase para gestionar conexión a MySQL
    static class DatabaseConnection {
        private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
        private static final String BBDD = "jdbc:mysql://localhost:3306/";
        private static final String DB_NAME = "Supermercado";
        private static final String USUARIO = "root";
        private static final String PASSWORD = "";

        public Connection conexionBBDD() {
            try {
                Class.forName(DRIVER);
                return DriverManager.getConnection(BBDD + DB_NAME, USUARIO, PASSWORD);
            } catch (ClassNotFoundException | SQLException e) {
                System.err.println("Error en DRIVER o conexión: " + e);
                return null;
            }
        }

        public void cerrarConexion(Connection connection) {
            try {
                if (connection != null && !connection.isClosed()) connection.close();
            } catch (SQLException e) {
                System.err.println("Error cerrando conexión: " + e);
            }
        }

        public void createDatabaseAndTable() {
            try (Connection connection = DriverManager.getConnection(BBDD, USUARIO, PASSWORD);
                 Statement statement = connection.createStatement()) {

                statement.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
                statement.executeUpdate("USE " + DB_NAME);

                statement.executeUpdate("CREATE TABLE IF NOT EXISTS usuario (" +
                        "usuario_id INT AUTO_INCREMENT PRIMARY KEY, " +
                        "nombre VARCHAR(100) NOT NULL, " +
                        "apellido VARCHAR(100) NOT NULL, " +
                        "dni VARCHAR(100) NOT NULL)");

                statement.executeUpdate("CREATE TABLE IF NOT EXISTS telefono (" +
                        "telefono VARCHAR(20) NOT NULL, " +
                        "usuario_id INT, " +
                        "PRIMARY KEY (telefono, usuario_id), " +
                        "FOREIGN KEY (usuario_id) REFERENCES usuario(usuario_id));");

                statement.executeUpdate("CREATE TABLE IF NOT EXISTS correo (" +
                        "correo VARCHAR(100) NOT NULL, " +
                        "usuario_id INT, " +
                        "PRIMARY KEY (correo, usuario_id), " +
                        "FOREIGN KEY (usuario_id) REFERENCES usuario(usuario_id));");

            } catch (SQLException e) {
                System.err.println("Error creando base de datos o tablas: " + e);
            }
        }
    }

    public static void main(String[] args) {
        DatabaseConnection db = new DatabaseConnection();
        db.createDatabaseAndTable();

        // ---- Leer JSON ----
        String json = "";
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(EjercicioPrincipalJSON.class.getResourceAsStream("/usuarios_Lola.json")))) {
            String linea;
            while ((linea = br.readLine()) != null) json += linea;
        } catch (IOException e) {
            System.err.println("Error leyendo JSON: " + e);
            return;
        }

        Gson gson = new Gson();
        Type listType = new TypeToken<List<Usuarios>>() {}.getType();
        List<Usuarios> listaUsuarios = gson.fromJson(json, listType);

        int id_usuario = 0;
        int id_usuarioDespuesJSON = listaUsuarios.size() + 1000;

        try (Connection connection = db.conexionBBDD()) {
            if (connection == null) return;
            Statement statement = connection.createStatement();

            // Insertar usuarios JSON
            for (Usuarios u : listaUsuarios) {
                id_usuario++;
                statement.executeUpdate("INSERT INTO usuario(nombre, apellido, dni) VALUES ('" +
                        u.getNombre() + "','" + u.getApellido() + "','" + u.getDni() + "');");

                for (String t : u.getTelefonos()) {
                    statement.executeUpdate("INSERT INTO telefono(telefono, usuario_id) VALUES ('" + t + "','" + id_usuario + "');");
                }
                for (String c : u.getCorreos()) {
                    statement.executeUpdate("INSERT INTO correo(correo, usuario_id) VALUES ('" + c + "','" + id_usuario + "');");
                }
            }

            // ---- Leer XML ----
            Document documento;
            try {
                DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                DocumentBuilder builder = factory.newDocumentBuilder();
                documento = builder.parse(EjercicioPrincipalJSON.class.getResourceAsStream("/usuarios_Carlos.xml"));
            } catch (ParserConfigurationException | SAXException | IOException e) {
                System.err.println("Error leyendo XML: " + e);
                return;
            }

            NodeList listaUsuario = documento.getElementsByTagName("Usuario");
            for (int i = 0; i < listaUsuario.getLength(); i++) {
                id_usuarioDespuesJSON++;
                Node usuario = listaUsuario.item(i);
                NodeList hijos = usuario.getChildNodes();

                String nombre = "", apellido = "", dni = "";
                List<String> telefonos = new ArrayList<>();
                List<String> correos = new ArrayList<>();

                for (int j = 0; j < hijos.getLength(); j++) {
                    Node hijo = hijos.item(j);
                    switch (hijo.getNodeName()) {
                        case "Nombre": nombre = hijo.getTextContent(); break;
                        case "Apellido": apellido = hijo.getTextContent(); break;
                        case "DNI": dni = hijo.getTextContent(); break;
                        case "Telefonos":
                            NodeList listaTel = hijo.getChildNodes();
                            for (int t = 0; t < listaTel.getLength(); t++)
                                if (listaTel.item(t).getNodeName().equals("Telefono"))
                                    telefonos.add(listaTel.item(t).getTextContent());
                            break;
                        case "Correos":
                            NodeList listaCorreo = hijo.getChildNodes();
                            for (int c = 0; c < listaCorreo.getLength(); c++)
                                if (listaCorreo.item(c).getNodeName().equals("Correo"))
                                    correos.add(listaCorreo.item(c).getTextContent());
                            break;
                    }
                }

                statement.executeUpdate("INSERT INTO usuario(usuario_id, nombre, apellido, dni) VALUES ('" +
                        id_usuarioDespuesJSON + "','" + nombre + "','" + apellido + "','" + dni + "');");

                for (String t : telefonos)
                    statement.executeUpdate("INSERT INTO telefono(telefono, usuario_id) VALUES ('" + t + "','" + id_usuarioDespuesJSON + "');");
                for (String c : correos)
                    statement.executeUpdate("INSERT INTO correo(correo, usuario_id) VALUES ('" + c + "','" + id_usuarioDespuesJSON + "');");
            }

            // ---- Tablas diferenciadas ----
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS usuarios_Carlos LIKE usuario;");
            statement.executeUpdate("INSERT INTO usuarios_Carlos (nombre, apellido, dni) SELECT nombre, apellido, dni FROM usuario WHERE usuario_id > 1000;");
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS usuarios_Lola LIKE usuario;");
            statement.executeUpdate("INSERT INTO usuarios_Lola (nombre, apellido, dni) SELECT nombre, apellido, dni FROM usuario WHERE usuario_id < 1000;");

        } catch (SQLException e) {
            System.err.println("Error al insertar en base de datos: " + e);
        }
    }
}


