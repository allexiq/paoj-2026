package com.pao.project.biblioteca.service;

import com.pao.project.biblioteca.model.Reader;
import com.pao.project.biblioteca.repository.CititorRepository;
import java.util.Collection;

public class UserService {
    private static UserService instance;
    private final CititorRepository cititorRepository = new CititorRepository();
    private final AuditService audit = AuditService.getInstance();

    private UserService() {}

    public static UserService getInstance() {
        if (instance == null) instance = new UserService();
        return instance;
    }

    public void addReader(Reader reader) {
        audit.logActiune("inregistreaza_cititor");
        cititorRepository.save(reader);
    }

    public void removeReader(String nume) {
        audit.logActiune("elimina_cititor");
        cititorRepository.delete(nume);
    }

    public Reader getReader(String nume) {
        audit.logActiune("cauta_cititor");
        return cititorRepository.findById(nume).orElse(null);
    }

    public Collection<Reader> getAllReaders() {
        audit.logActiune("listeaza_cititori");
        return cititorRepository.findAll();
    }
}