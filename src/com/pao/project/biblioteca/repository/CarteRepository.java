package com.pao.project.biblioteca.repository;

import com.pao.project.biblioteca.model.*;
import com.pao.project.biblioteca.util.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class CarteRepository implements Repository<LibraryItem, ISBN> {
    private final Connection connection = DatabaseConnection.getInstance().getConnection();

    @Override
    public void save(LibraryItem entity) {
        String sqlBaza = "INSERT INTO carti (isbn, titlu, autor_nume, disponibil) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sqlBaza)) {
            ps.setString(1, entity.getIsbn().getCode());
            ps.setString(2, entity.getTitle());
            ps.setString(3, entity.getAuthor().getName());
            ps.setBoolean(4, entity.isAvailable());
            ps.executeUpdate();

            if (entity instanceof PhysicalBook) {
                String sqlFizic = "INSERT INTO carti_fizice (isbn, raft) VALUES (?, ?)";
                try (PreparedStatement psF = connection.prepareStatement(sqlFizic)) {
                    psF.setString(1, entity.getIsbn().getCode());
                    psF.setInt(2, ((PhysicalBook) entity).getShelfNumber());
                    psF.executeUpdate();
                }
            } else if (entity instanceof DigitalBook) {
                String sqlDigital = "INSERT INTO carti_digitale (isbn, dimensiune_mb) VALUES (?, ?)";
                try (PreparedStatement psD = connection.prepareStatement(sqlDigital)) {
                    psD.setString(1, entity.getIsbn().getCode());
                    psD.setDouble(2, ((DigitalBook) entity).getFileSizeMB());
                    psD.executeUpdate();
                }
            }
            if (!connection.getAutoCommit()) {
                connection.commit();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public Optional<LibraryItem> findById(ISBN isbn) {
        String sql = "SELECT c.*, cf.raft, cd.dimensiune_mb FROM carti c " +
                "LEFT JOIN carti_fizice cf ON c.isbn = cf.isbn " +
                "LEFT JOIN carti_digitale cd ON c.isbn = cd.isbn WHERE c.isbn = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, isbn.getCode());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Author autor = new Author("A_ID", rs.getString("autor_nume"));
                    LibraryItem item;
                    if (rs.getObject("raft") != null) {
                        item = new PhysicalBook(isbn, rs.getString("titlu"), autor, rs.getInt("raft"));
                    } else {
                        item = new DigitalBook(isbn, rs.getString("titlu"), autor, rs.getDouble("dimensiune_mb"));
                    }
                    item.setAvailable(rs.getBoolean("disponibil"));
                    return Optional.of(item);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public List<LibraryItem> findAll() {
        List<LibraryItem> lista = new ArrayList<>();
        String sql = "SELECT c.*, cf.raft, cd.dimensiune_mb FROM carti c " +
                "LEFT JOIN carti_fizice cf ON c.isbn = cf.isbn " +
                "LEFT JOIN carti_digitale cd ON c.isbn = cd.isbn";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ISBN isbn = new ISBN(rs.getString("isbn"));
                Author autor = new Author("A_ID", rs.getString("autor_nume"));
                LibraryItem item;
                if (rs.getObject("raft") != null) {
                    item = new PhysicalBook(isbn, rs.getString("titlu"), autor, rs.getInt("raft"));
                } else {
                    item = new DigitalBook(isbn, rs.getString("titlu"), autor, rs.getDouble("dimensiune_mb"));
                }
                item.setAvailable(rs.getBoolean("disponibil"));
                lista.add(item);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    @Override
    public void update(LibraryItem entity) {
        String sql = "UPDATE carti SET titlu = ?, disponibil = ? WHERE isbn = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, entity.getTitle());
            ps.setBoolean(2, entity.isAvailable());
            ps.setString(3, entity.getIsbn().getCode());
            ps.executeUpdate();
            if (!connection.getAutoCommit()) {
                connection.commit();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(ISBN isbn) {
        String sql = "DELETE FROM carti WHERE isbn = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, isbn.getCode());
            ps.executeUpdate();
            if (!connection.getAutoCommit()) {
                connection.commit();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}