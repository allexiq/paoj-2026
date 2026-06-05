package com.pao.project.biblioteca.service;

import com.pao.project.biblioteca.model.*;
import com.pao.project.biblioteca.exception.*;
import com.pao.project.biblioteca.repository.*;
import com.pao.project.biblioteca.util.DatabaseConnection;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class LibraryService {
    private static LibraryService instance;
    private final CarteRepository carteRepository = new CarteRepository();
    private final AutorRepository autorRepository = new AutorRepository();
    private final Connection connection = DatabaseConnection.getInstance().getConnection();
    private final AuditService audit = AuditService.getInstance();

    private LibraryService() {}

    public static LibraryService getInstance() {
        if (instance == null) instance = new LibraryService();
        return instance;
    }

    public void addItem(LibraryItem item) {
        audit.logActiune("adauga_carte");
        autorRepository.save(item.getAuthor());
        carteRepository.save(item);
    }

    public void loanItem(ISBN isbn, Reader reader) throws Exception {
        audit.logActiune("imprumuta_carte");
        LibraryItem item = findByIsbn(isbn);
        if (!item.isAvailable()) throw new ItemNotAvailableException("Cartea nu este disponibila.");

        try {
            connection.setAutoCommit(false);

            String sqlImprumut = "INSERT INTO imprumuturi (cititor_nume, carte_isbn, data_imprumut) VALUES (?, ?, ?)";
            try (PreparedStatement ps1 = connection.prepareStatement(sqlImprumut)) {
                ps1.setString(1, reader.getName());
                ps1.setString(2, isbn.getCode());
                ps1.setString(3, LocalDateTime.now().toString());
                ps1.executeUpdate();
            }

            item.setAvailable(false);
            carteRepository.update(item);

            connection.commit();
            reader.addLoanToHistory(item.getTitle());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void returnItem(ISBN isbn) throws EntityNotFoundException {
        audit.logActiune("returneaza_carte");
        LibraryItem item = findByIsbn(isbn);
        item.setAvailable(true);
        carteRepository.update(item);
    }

    public boolean isAvailable(ISBN isbn) throws EntityNotFoundException {
        audit.logActiune("verifica_disponibilitate");
        return findByIsbn(isbn).isAvailable();
    }

    public LibraryItem findByIsbn(ISBN isbn) throws EntityNotFoundException {
        audit.logActiune("cauta_carte_isbn");
        return carteRepository.findById(isbn)
                .orElseThrow(() -> new EntityNotFoundException("Cod negasit: " + isbn));
    }

    public List<LibraryItem> getAllItems() {
        audit.logActiune("listeaza_catalog");
        List<LibraryItem> list = carteRepository.findAll();
        Collections.sort(list);
        return list;
    }

    public void removeItem(ISBN isbn) {
        audit.logActiune("elimina_carte");
        carteRepository.delete(isbn);
    }

    public void afiseazaCititoriCuNumarCarti() {
        audit.logActiune("join_cititori_numar_carti");
        String sql = "SELECT c.nume, COUNT(i.id) AS total FROM cititori c " +
                "LEFT JOIN imprumuturi i ON c.nume = i.cititor_nume " +
                "GROUP BY c.nume";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\n--- Cititori si numar carti imprumutate ---");
            while (rs.next()) {
                System.out.println("Cititor: " + rs.getString("nume") + " | Total: " + rs.getInt("total"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void afiseazaCartiImprumutateCuAutor() {
        audit.logActiune("join_carti_autor");
        String sql = "SELECT DISTINCT c.titlu, a.nume FROM imprumuturi i " +
                "JOIN carti c ON i.carte_isbn = c.isbn " +
                "JOIN autori a ON c.autor_nume = a.nume";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\n--- Carti imprumutate cu informatii despre Autor ---");
            while (rs.next()) {
                System.out.println("Titlu: " + rs.getString("titlu") + " | Autor: " + rs.getString("nume"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void afiseazaToateImprumuturileActive() {
        audit.logActiune("join_imprumuturi_active");
        String sql = "SELECT i.cititor_nume, c.titlu, i.data_imprumut FROM imprumuturi i " +
                "JOIN carti c ON i.carte_isbn = c.isbn " +
                "WHERE c.disponibil = false";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\n--- Imprumuturi active in sistem ---");
            while (rs.next()) {
                System.out.println("Cititor: " + rs.getString("cititor_nume") +
                        " | Carte: " + rs.getString("titlu") +
                        " | Data: " + rs.getString("data_imprumut"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public Map<Author, List<LibraryItem>> groupBooksByAuthor() {
        audit.logActiune("grupare_carti_autor");
        Map<Author, List<LibraryItem>> map = new HashMap<>();
        for (LibraryItem item : getAllItems()) {
            map.computeIfAbsent(item.getAuthor(), k -> new ArrayList<>()).add(item);
        }
        return map;
    }
}