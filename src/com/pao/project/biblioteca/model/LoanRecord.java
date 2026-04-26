package com.pao.project.biblioteca.model;
import java.time.LocalDate;

public class LoanRecord {
    private String bookTitle;
    private LocalDate loanDate;

    public LoanRecord(String bookTitle) {
        this.bookTitle=bookTitle;
        this.loanDate=LocalDate.now();
    }

    @Override
    public String toString() { return "Cartea '" + bookTitle + "' imprumutata la data de " + loanDate; }
}
