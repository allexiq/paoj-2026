package com.pao.project.biblioteca.model;

import java.util.Objects;

public final class ISBN {
    private final String code;

    public ISBN(String code) {
        this.code=code;
    }

    public String getCode() { return code; }

    @Override
    public boolean equals(Object o) {
        if (this==o) return true;
        if (o==null||getClass()!=o.getClass()) return false;
        ISBN isbn=(ISBN) o;
        return Objects.equals(code, isbn.code);
    }

    @Override
    public int hashCode() { return Objects.hash(code); }

    @Override
    public String toString() { return code; }
}
