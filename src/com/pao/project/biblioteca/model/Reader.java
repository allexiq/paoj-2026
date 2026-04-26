package com.pao.project.biblioteca.model;
import java.util.ArrayList;
import java.util.List;

public class Reader extends Person {
    private List<LoanRecord> loanHistory;
    public Reader(String id, String name) {
        super(id, name);
        this.loanHistory=new ArrayList<>();
    }
    public void addLoanToHistory(String title) {
        loanHistory.add(new LoanRecord(title));
    }
    public List<LoanRecord> getLoanHistory() {
        return loanHistory;
    }
    @Override
    public String getRole() { return "READER"; }

    @Override
    public String toString() { return "Cititor [" + id + "]: " + name; }
}