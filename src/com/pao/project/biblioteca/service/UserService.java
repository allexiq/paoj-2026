package com.pao.project.biblioteca.service;
import com.pao.project.biblioteca.model.*;
import java.util.*;

public class UserService {
    private static UserService instance;
    private Map<String, Reader> readersMap; // Folosim Map pentru cautare/stergere rapida dupa ID
    private UserService() {
        readersMap=new HashMap<>();
    }
    public static UserService getInstance() {
        if (instance==null) instance=new UserService();
        return instance;
    }
    public void addReader(Reader reader) {
        readersMap.put(reader.getId(), reader);
    }
    public void removeReader(String id) {
        readersMap.remove(id);
    }
    public Reader getReader(String id) {
        return readersMap.get(id);
    }
    public Collection<Reader> getAllReaders() {
        return readersMap.values();
    }
}
