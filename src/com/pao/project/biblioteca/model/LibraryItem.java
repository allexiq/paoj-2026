package com.pao.project.biblioteca.model;

import java.util.Objects;

public abstract class LibraryItem implements Comparable<LibraryItem> {
    protected ISBN isbn;
    protected String title;
    protected Author author;
    protected boolean isAvailable;

    public LibraryItem(ISBN isbn, String title, Author author) {
        this.isbn=isbn;
        this.title=title;
        this.author=author;
        this.isAvailable=true;
    }

    public ISBN getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public Author getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }

    @Override
    public int compareTo(LibraryItem other) {
        return this.title.compareToIgnoreCase(other.title);
    }

    @Override
    public boolean equals(Object o) {
        if (this==o) return true;
        if (o==null||getClass()!=o.getClass()) return false;
        LibraryItem item=(LibraryItem) o;
        return Objects.equals(isbn, item.isbn);
    }

    @Override
    public int hashCode() { return Objects.hash(isbn); }

    @Override
    public String toString() {
        return title + " de " + author.getName() + " (Cod: " + isbn + ")";
    }
}
