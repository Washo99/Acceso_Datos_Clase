package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionCine {
    private static final String URL = "jdbc:postgresql://localhost:5432/Cine";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Error conectando: " + e.getMessage());
            return null;
        }
    }
}

