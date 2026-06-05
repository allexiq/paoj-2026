package com.pao.laboratory13.exercise1;

public class ProtocolEngine {
    private StareSesiune stare = StareSesiune.INIT;
    private String currentUser = null;
    private int historyCount = 0;

    public void proceseazaComanda(String linie) {
        if (linie == null || linie.trim().isEmpty()) {
            return;
        }

        String[] tokens = linie.trim().split("\\s+");
        String comanda = tokens[0];

        switch (comanda) {
            case "AUTH":
                executaAuth(tokens);
                break;
            case "OPEN":
                executaOpen(tokens);
                break;
            case "SEND":
                executaSend(tokens);
                break;
            case "BROADCAST":
                executaBroadcast(tokens);
                break;
            case "HISTORY":
                executaHistory(tokens);
                break;
            case "CLOSE":
                executaClose(tokens);
                break;
            default:
                System.out.println("ERR E_PARSE UNKNOWN_COMMAND");
                break;
        }
    }

    private void executaAuth(String[] tokens) {
        if (tokens.length < 2) {
            System.out.println("ERR E_PARSE AUTH");
            return;
        }
        if (stare == StareSesiune.CLOSED) {
            System.out.println("ERR E_STATE CLOSED");
            return;
        }

        currentUser = tokens[1];
        stare = StareSesiune.AUTH;
        historyCount = 0;
        System.out.println("OK AUTH user=" + currentUser);
    }

    private void executaOpen(String[] tokens) {
        if (tokens.length > 1) {
            System.out.println("ERR E_PARSE OPEN");
            return;
        }
        if (stare == StareSesiune.CLOSED) {
            System.out.println("ERR E_STATE CLOSED");
            return;
        }
        if (stare == StareSesiune.OPEN) {
            System.out.println("ERR E_STATE ALREADY_OPEN");
            return;
        }
        if (stare == StareSesiune.INIT) {
            System.out.println("ERR E_STATE NOT_OPEN");
            return;
        }

        stare = StareSesiune.OPEN;
        System.out.println("OK OPEN");
    }

    private void executaSend(String[] tokens) {
        if (tokens.length < 2) {
            System.out.println("ERR E_PARSE SEND");
            return;
        }
        if (stare == StareSesiune.CLOSED) {
            System.out.println("ERR E_STATE CLOSED");
            return;
        }
        if (stare != StareSesiune.OPEN) {
            System.out.println("ERR E_STATE NOT_OPEN");
            return;
        }

        historyCount++;
        System.out.println("OK OPEN sent");
    }

    private void executaBroadcast(String[] tokens) {
        if (tokens.length < 2) {
            System.out.println("ERR E_PARSE BROADCAST");
            return;
        }
        if (stare == StareSesiune.CLOSED) {
            System.out.println("ERR E_STATE CLOSED");
            return;
        }
        if (stare != StareSesiune.OPEN) {
            System.out.println("ERR E_STATE NOT_OPEN");
            return;
        }

        historyCount++;
        System.out.println("OK OPEN broadcast");
    }

    private void executaHistory(String[] tokens) {
        if (tokens.length > 1) {
            System.out.println("ERR E_PARSE HISTORY");
            return;
        }
        if (stare == StareSesiune.CLOSED) {
            System.out.println("ERR E_STATE CLOSED");
            return;
        }
        if (stare != StareSesiune.OPEN) {
            System.out.println("ERR E_STATE NOT_OPEN");
            return;
        }

        System.out.println("OK OPEN history=" + historyCount);
    }

    private void executaClose(String[] tokens) {
        if (tokens.length > 1) {
            System.out.println("ERR E_PARSE CLOSE");
            return;
        }
        if (stare == StareSesiune.CLOSED) {
            System.out.println("ERR E_STATE CLOSED");
            return;
        }
        if (stare == StareSesiune.INIT || stare == StareSesiune.AUTH) {
            System.out.println("ERR E_STATE NOT_OPEN");
            return;
        }

        stare = StareSesiune.CLOSED;
        System.out.println("OK CLOSED");
    }
}