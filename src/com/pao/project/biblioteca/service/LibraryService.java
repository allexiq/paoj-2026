package com.pao.project.biblioteca.service;
import com.pao.project.biblioteca.model.*;
import com.pao.project.biblioteca.exception.*;

import java.util.*;

public class LibraryService {
    private static LibraryService instance;
    private Set<LibraryItem> sortedItemsCatalog;
    private Map<ISBN, LibraryItem> itemsByIsbn;

    private LibraryService() {
        sortedItemsCatalog=new TreeSet<>();
        itemsByIsbn=new HashMap<>();
    }

    public static LibraryService getInstance() {
        if (instance==null) instance=new LibraryService();
        return instance;
    }

    public void addItem(LibraryItem item) {
        if (item!=null) {
            sortedItemsCatalog.add(item);
            itemsByIsbn.put(item.getIsbn(), item);
        }
    }
    public void loanItem(ISBN isbn, Reader reader) throws EntityNotFoundException, ItemNotAvailableException {
        LibraryItem item=findByIsbn(isbn);
        if (!item.isAvailable()) throw new ItemNotAvailableException("Cartea nu este disponibila.");
        item.setAvailable(false);
        reader.addLoanToHistory(item.getTitle());
    }
    public void returnItem(ISBN isbn) throws EntityNotFoundException {
        LibraryItem item=findByIsbn(isbn);
        item.setAvailable(true);
    }
    public boolean isAvailable(ISBN isbn) throws EntityNotFoundException {
        return findByIsbn(isbn).isAvailable();
    }
    public LibraryItem findByIsbn(ISBN isbn) throws EntityNotFoundException {
        LibraryItem item = itemsByIsbn.get(isbn);
        if (item == null) throw new EntityNotFoundException("Cod negasit: "+isbn);
        return item;
    }
    public Set<LibraryItem> getAllItems() { return sortedItemsCatalog; }
    public Map<Author, List<LibraryItem>> groupBooksByAuthor() {
        Map<Author, List<LibraryItem>> map=new HashMap<>();
        for (LibraryItem item : sortedItemsCatalog) {
            map.computeIfAbsent(item.getAuthor(), k->new ArrayList<>()).add(item);
        }
        return map;
    }
}