package com.pao.laboratory05.angajati;

import java.util.Arrays;

public class AngajatService {
    private Angajat[] angajati;

    private AngajatService() {
        this.angajati = new Angajat[0];
    }

    // Holder intern static (Bill Pugh Singleton)
    private static class Holder {
        private static final AngajatService INSTANCE = new AngajatService();
    }

    public static AngajatService getInstance() {
        return Holder.INSTANCE;
    }

    public void addAngajat(Angajat a) {
        // Pattern-ul de resize manual pentru array
        Angajat[] newAngajati = new Angajat[angajati.length + 1];
        System.arraycopy(angajati, 0, newAngajati, 0, angajati.length);
        newAngajati[angajati.length] = a;
        this.angajati = newAngajati;

        System.out.println("Angajat adăugat: " + a.getNume());
    }

    public void printAll() {
        System.out.println("--- Toți angajații (ordinea adăugării) ---");
        for (Angajat a : angajati) {
            System.out.println(a);
        }
    }

    public void listBySalary() {
        System.out.println("--- Angajați sortați după salariu (descrescător) ---");
        // Clonăm array-ul pentru a nu strica ordinea originală
        Angajat[] copy = angajati.clone();
        // Folosește compareTo din clasa Angajat (natural order)
        Arrays.sort(copy);

        for (Angajat a : copy) {
            System.out.println(a);
        }
    }

    public void findByDepartament(String numeDept) {
        System.out.println("--- Căutare în departamentul: " + numeDept + " ---");
        boolean gasit = false;

        for (Angajat a : angajati) {
            // Accesăm record-ul Departament prin metoda nume()
            if (a.getDepartament().nume().equalsIgnoreCase(numeDept)) {
                System.out.println(a);
                gasit = true;
            }
        }

        if (!gasit) {
            System.out.println("Niciun angajat în departamentul: " + numeDept);
        }
    }
}
