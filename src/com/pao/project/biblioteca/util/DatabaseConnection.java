package com.pao.project.biblioteca.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;

    private DatabaseConnection() {
        // Cautarea incepe cu "/" pentru a pleca direct de la radacina folderului src
        try (InputStream input = DatabaseConnection.class.getResourceAsStream("/resources/db.properties")) {
            Properties prop = new Properties();
            if (input == null) {
                throw new RuntimeException("Nu s-a gasit fisierul db.properties in src/resources/");
            }
            prop.load(input);

            String url = prop.getProperty("db.url");
            String user = prop.getProperty("db.user");
            String pass = prop.getProperty("db.password");

            this.connection = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Eroare la initializarea conexiunii BD: " + e.getMessage());
        }
    }

    public static synchronized DatabaseConnection getInstance() {
        try {
            if (instance == null || instance.getConnection().isClosed()) {
                instance = new DatabaseConnection();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}
