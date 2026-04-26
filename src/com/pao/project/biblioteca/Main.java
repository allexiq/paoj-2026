package com.pao.project.biblioteca;

import com.pao.project.biblioteca.model.*;
import com.pao.project.biblioteca.service.*;
import com.pao.project.biblioteca.exception.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        LibraryService libService=LibraryService.getInstance();
        UserService userService=UserService.getInstance();
        Scanner scanner=new Scanner(System.in);
        boolean running=true;
        while (running) {
            System.out.println("\nMeniu");
            System.out.println("1. Adauga carte si autor");
            System.out.println("2. Inregistreaza cititor");
            System.out.println("3. Imprumuta o carte");
            System.out.println("4. Returneaza o carte");
            System.out.println("5. Cauta carti dupa autor");
            System.out.println("6. Afiseaza toate cartile");
            System.out.println("7. Istoric imprumuturi cititor");
            System.out.println("8. Verifica disponibilitate");
            System.out.println("9. Sterge un cititor");
            System.out.println("0. Exit");
            System.out.print("Alege: ");

            String option=scanner.nextLine();

            try {
                switch (option) {
                    case "1":
                        System.out.print("1=Fizica; 2=Digitala ");
                        String tip=scanner.nextLine();
                        System.out.print("Cod: ");
                        ISBN isbn=new ISBN(scanner.nextLine());
                        System.out.print("Titlu: ");
                        String titlu=scanner.nextLine();
                        System.out.print("Nume Autor: ");
                        String numeA=scanner.nextLine();

                        Author autor=new Author(numeA, numeA);

                        if (tip.equals("1")) {
                            libService.addItem(new PhysicalBook(isbn, titlu, autor, 0));
                        } else {
                            libService.addItem(new DigitalBook(isbn, titlu, autor, 0.0));
                        }
                        System.out.println("Carte adaugata cu succes!");
                        break;

                    case "2":
                        System.out.print("Nume Cititor: ");
                        String numeR=scanner.nextLine();
                        userService.addReader(new Reader(numeR, numeR));
                        System.out.println("Cititor inregistrat");
                        break;

                    case "3":
                        System.out.print("Cod: ");
                        ISBN isbnL=new ISBN(scanner.nextLine());
                        System.out.print("Nume Cititor: ");
                        String nrc=scanner.nextLine();
                        Reader rL=userService.getReader(nrc);
                        if (rL==null) throw new EntityNotFoundException("Cititorul inexistent");
                        libService.loanItem(isbnL, rL);
                        System.out.println("Imprumut realizat");
                        break;

                    case "4":
                        System.out.print("Cod carte de returnat: ");
                        libService.returnItem(new ISBN(scanner.nextLine()));
                        System.out.println("Carte returnata");
                        break;

                    case "5":
                        System.out.println("Grupare carti pe autori:");
                        System.out.println(libService.groupBooksByAuthor());
                        break;

                    case "6":
                        libService.getAllItems().forEach(System.out::println);
                        break;

                    case "7":
                        System.out.print("Nume Cititor: ");
                        Reader rH=userService.getReader(scanner.nextLine());
                        if (rH!=null) System.out.println(rH.getLoanHistory());
                        else System.out.println("Nu exista acest cititor");
                        break;

                    case "8":
                        System.out.print("Cod: ");
                        boolean d = libService.isAvailable(new ISBN(scanner.nextLine()));
                        System.out.println("Disponibil: " + (d ? "DA" : "NU"));
                        break;

                    case "9":
                        System.out.print("Nume cititor de eliminat: ");
                        userService.removeReader(scanner.nextLine());
                        System.out.println("Cititor eliminat");
                        break;

                    case "0":
                        running = false;
                        break;
                }
            } catch (Exception e) {
                System.out.println("Eroare: " + e.getMessage());
            }
        }
    }
}