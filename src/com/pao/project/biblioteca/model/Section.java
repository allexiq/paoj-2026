package com.pao.project.biblioteca.model;

import java.util.ArrayList;
import java.util.List;

public class Section {
    private String name;
    private List<LibraryItem> items;

    public Section(String name) {
        this.name=name;
        this.items=new ArrayList<>();
    }

    public String getName() { return name; }
    public List<LibraryItem> getItems() { return items; }
}