package com.relojmarcador.futurotech;

import com.relojmarcador.futurotech.relojmarcadorEntity;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class relojmarcadorDAO {

    private ConnectionDB connectionDB;

    public relojmarcadorDAO() {
        connectionDB = new ConnectionDB();
    }

    public boolean insertMarcacion(relojmarcadorEntity entity) throws SQLException {
        // La consulta SQL ahora solo necesita los campos que la aplicación proporciona directamente.
        // Los campos con DEFAULT en la BD (fe_registro, usr_creacion, estado, fecha_modificacion, usr_modificacion)
        // se manejan automáticamente por la base de datos o se les asigna un valor por defecto.
        String query = "INSERT INTO marcaciones (nombre, tipo_marcacion, fecha_hora, usr_creacion, estado) VALUES (?, ?, ?, ?, ?)";
        Connection connection = null;

        try {
            connection = connectionDB.connect();
            PreparedStatement preparedStatement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setString(1, entity.getNombre());
            preparedStatement.setString(2, entity.getTipoMarcacion());
            preparedStatement.setTimestamp(3, Timestamp.valueOf(entity.getFechaHora()));
            // Aquí puedes decidir si pasas un usuario dinámico o un valor por defecto.
            // Si la BD tiene DEFAULT 'SYSTEM', puedes omitirlos en el INSERT si no los vas a establecer desde Java.
            // Si quieres establecerlos desde Java:
            preparedStatement.setString(4, "rmiranda"); // O entity.getUsrCreacion() si lo pasas desde el controlador
            preparedStatement.setString(5, "ACTIVO"); // O entity.getEstado()

            int affectedRows = preparedStatement.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        entity.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            System.err.println("Error al guardar la marcación: " + e.getMessage());
            throw e;
        } finally {
            connectionDB.disconnect();
        }
    }

    public List<relojmarcadorEntity> getAllMarcaciones() throws SQLException {
        List<relojmarcadorEntity> lstMarcaciones = new ArrayList<>();
        // ¡La consulta SELECT debe incluir todos los nuevos campos que quieres recuperar!
        String query = "SELECT id, nombre, tipo_marcacion, fecha_hora, fe_registro, usr_creacion, estado, fecha_modificacion, usr_modificacion FROM marcaciones ORDER BY fe_registro DESC";
        Connection connection = null;

        try {
            connection = connectionDB.connect();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                relojmarcadorEntity entity = new relojmarcadorEntity(
                    resultSet.getInt("id"),
                    resultSet.getString("nombre"),
                    resultSet.getString("tipo_marcacion"),
                    resultSet.getTimestamp("fecha_hora").toLocalDateTime(),
                    // Lee los nuevos campos
                    resultSet.getTimestamp("fe_registro") != null ? resultSet.getTimestamp("fe_registro").toLocalDateTime() : null,
                    resultSet.getString("usr_creacion"),
                    resultSet.getString("estado"),
                    resultSet.getTimestamp("fecha_modificacion") != null ? resultSet.getTimestamp("fecha_modificacion").toLocalDateTime() : null,
                    resultSet.getString("usr_modificacion")
                );
                lstMarcaciones.add(entity);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener las marcaciones: " + e.getMessage());
            throw e;
        } finally {
            connectionDB.disconnect();
        }
        return lstMarcaciones;
    }

    // El método getMarcacionById (opcional) también debería incluir los nuevos campos si los quieres recuperar.
    public relojmarcadorEntity getMarcacionById(int id) throws SQLException {
        String query = "SELECT id, nombre, tipo_marcacion, fecha_hora, fe_registro, usr_creacion, estado, fecha_modificacion, usr_modificacion FROM marcaciones WHERE id = ?";
        Connection connection = null;

        try {
            connection = connectionDB.connect();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return new relojmarcadorEntity(
                    resultSet.getInt("id"),
                    resultSet.getString("nombre"),
                    resultSet.getString("tipo_marcacion"),
                    resultSet.getTimestamp("fecha_hora").toLocalDateTime(),
                    resultSet.getTimestamp("fe_registro") != null ? resultSet.getTimestamp("fe_registro").toLocalDateTime() : null,
                    resultSet.getString("usr_creacion"),
                    resultSet.getString("estado"),
                    resultSet.getTimestamp("fecha_modificacion") != null ? resultSet.getTimestamp("fecha_modificacion").toLocalDateTime() : null,
                    resultSet.getString("usr_modificacion")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar la marcación por ID: " + e.getMessage());
            throw e;
        } finally {
            connectionDB.disconnect();
        }
        return null;
    }
}