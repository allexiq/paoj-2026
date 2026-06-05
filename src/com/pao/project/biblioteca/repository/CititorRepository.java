package com.pao.project.biblioteca.repository;

import com.pao.project.biblioteca.model.Reader;
import com.pao.project.biblioteca.util.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class CititorRepository implements Repository<Reader, String> {
    private final Connection connection = DatabaseConnection.getInstance().getConnection();

    @Override
    public void save(Reader entity) {
        String sql = "INSERT INTO cititori (nume) VALUES (?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, entity.getName());
            ps.executeUpdate();
            if (!connection.getAutoCommit()) {
                connection.commit();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public Optional<Reader> findById(String nume) {
        String sql = "SELECT * FROM cititori WHERE nume = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, nume);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Reader("R_ID", rs.getString("nume")));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public List<Reader> findAll() {
        List<Reader> cititori = new ArrayList<>();
        String sql = "SELECT * FROM cititori";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cititori.add(new Reader("R_ID", rs.getString("nume")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return cititori;
    }

    @Override
    public void update(Reader entity) {}

    @Override
    public void delete(String nume) {
        String sql = "DELETE FROM cititori WHERE nume = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, nume);
            ps.executeUpdate();
            if (!connection.getAutoCommit()) {
                connection.commit();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}