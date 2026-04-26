package com.pao.project.biblioteca.model;

public class DigitalBook extends LibraryItem {
    private double MB;

    public DigitalBook(ISBN isbn, String title, Author author, double MB) {
        super(isbn, title, author);
        this.MB=MB;
    }

    public double getFileSizeMB() { return MB; }
}
