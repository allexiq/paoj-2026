package com.pao.project.biblioteca.repository;

import com.pao.project.biblioteca.model.Author;
import com.pao.project.biblioteca.util.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class AutorRepository implements Repository<Author, String> {
    private final Connection connection = DatabaseConnection.getInstance().getConnection();

    @Override
    public void save(Author entity) {
        String sql = "INSERT IGNORE INTO autori (nume) VALUES (?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, entity.getName());
            ps.executeUpdate();
            if (!connection.getAutoCommit()) {
                connection.commit();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public Optional<Author> findById(String nume) {
        String sql = "SELECT * FROM autori WHERE nume = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, nume);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Author("A_ID", rs.getString("nume")));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public List<Author> findAll() {
        List<Author> autori = new ArrayList<>();
        String sql = "SELECT * FROM autori";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                autori.add(new Author("A_ID", rs.getString("nume")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return autori;
    }

    @Override
    public void update(Author entity) {}

    @Override
    public void delete(String nume) {
        String sql = "DELETE FROM autori WHERE nume = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, nume);
            ps.executeUpdate();
            if (!connection.getAutoCommit()) {
                connection.commit();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}