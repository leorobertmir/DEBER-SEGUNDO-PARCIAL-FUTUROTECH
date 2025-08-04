package com.relojmarcador.futurotech;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String DB_URL = "jdbc:mysql://localhost:3307/relojmarcadorft?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "futuretech";
    private static final String DB_PASSWORD = "ft1";

    private Connection connection; // Declarar la conexión como un campo de la clase

    public Connection connect() throws SQLException {
        // Si la conexión ya está abierta y no está cerrada, la devolvemos.
        // Esto evita abrir múltiples conexiones innecesarias.
        if (connection == null || connection.isClosed()) {
            try {
                // Carga el driver JDBC si no se ha hecho automáticamente (opcional con JDBC 4.0+)
                // Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                System.out.println("Conexión a la base de datos abierta.");
            } catch (SQLException e) {
                System.err.println("Error al conectar a la base de datos: " + e.getMessage());
                throw e; // Re-lanza la excepción para que el DAO la maneje
            }
        }
        return connection;
    }

    public void disconnect() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Conexión a la base de datos cerrada.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            } finally {
                connection = null; // Asegura que la conexión sea nula después de cerrar
            }
        }
    }
}