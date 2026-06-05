package com.pao.laboratory11.exercise3.bonus.model;


import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public final class Snapshot {
    private final Map<String, Long> countByCountry;
    private final Map<String, Long> countByChannel;
    private final BigDecimal totalAmount;
    private final List<Transaction> topTransactions;

    public Snapshot(Map<String, Long> byCountry, Map<String, Long> byChannel, BigDecimal total, List<Transaction> top) {
        this.countByCountry = Map.copyOf(byCountry);
        this.countByChannel = Map.copyOf(byChannel);
        this.totalAmount = total;
        this.topTransactions = List.copyOf(top);
    }

    public Map<String, Long> getCountByCountry() { return countByCountry; }
    public Map<String, Long> getCountByChannel() { return countByChannel; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public List<Transaction> getTopTransactions() { return topTransactions; }
}