package com.pao.project.biblioteca.model;

public class PhysicalBook extends LibraryItem {
    private int shelfNumber;

    public PhysicalBook(ISBN isbn, String title, Author author, int shelfNumber) {
        super(isbn, title, author);
        this.shelfNumber=shelfNumber;
    }

    public int getShelfNumber() { return shelfNumber; }
}
