package com.pao.project.biblioteca.model;

public class Author extends Person {
    public Author(String id, String name) {
        super(id,name);
    }

    @Override
    public String getRole() { return "AUTHOR"; }

    @Override
    public String toString() { return "Autor: " +name; }
}