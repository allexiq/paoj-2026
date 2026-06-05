package com.pao.laboratory11.exercise1;

import java.util.Set;

public class Transaction {
    private final int id;
    private final double amount;
    private final String date;
    private final String country;
    private final String channel;

    private static final Set<String> HIGH_RISK_COUNTRIES = Set.of("RU", "NG", "IR", "KP", "SY");
    private static final int FLAG_THRESHOLD = 60;

    public Transaction(int id, double amount, String date, String country, String channel) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.country = country;
        this.channel = channel;
    }

    public int getId() { return id; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public String getCountry() { return country; }
    public String getChannel() { return channel; }

    public int getRiskScore() {
        int amountScore = 0;
        if (amount >= 5000) {
            amountScore = 70;
        } else if (amount >= 1000) {
            amountScore = 40;
        } else if (amount >= 500) {
            amountScore = 20;
        } else if (amount <= 100) {
            amountScore = 5;
        }

        int countryScore = HIGH_RISK_COUNTRIES.contains(country) ? 25 : 0;

        int channelScore = switch (channel) {
            case "WEB" -> 15;
            case "APP" -> 10;
            case "CRYPTO" -> 30;
            case "POS" -> 5;
            case "ATM" -> 0;
            default -> 0;
        };

        return amountScore + countryScore + channelScore;
    }

    public String getVerdict() {
        return getRiskScore() >= FLAG_THRESHOLD ? "FLAG" : "ALLOW";
    }

    public boolean isFlagged() {
        return getRiskScore() >= FLAG_THRESHOLD;
    }
}