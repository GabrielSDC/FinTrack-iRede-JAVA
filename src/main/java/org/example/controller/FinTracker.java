package org.example.controller;

import org.example.model.Transacao;

import java.util.ArrayList;

public class FinTracker {
    ArrayList<Transacao> transactions = new ArrayList<>();

    public void addTransaction(Transacao transacao) {
        transactions.add(transacao);
        System.out.println("Transação adicionada com sucesso!\n");
    }

    public void listTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("Você ainda não realizou nenhuma transação!\n");
            return;
        }

        System.out.println("Valor          | Descrição");
        System.out.println("---------------+-----------------------");

        for (Transacao transacao : transactions) {
            System.out.println(transacao);
        }

        System.out.println("---------------------------------------\n");
    }

    public void showBalance() {
        double balance = 0;

        for (Transacao transacao : transactions) {
            balance += transacao.getValor() * (!transacao.getTipo().equals("despesa") ? -1 : 1);
        }

        System.out.printf("Saldo atual: %cR$ %.2f\n\n", balance < 0 ? '-' : ' ', Math.abs(balance));
    }

    public void removeTransaction(int index) {
        if (transactions.isEmpty()) {
            System.out.println("Não há transações a serem removidas!\n");
            return;
        }

        if (index <= 0 || index > transactions.size()) {
            System.out.println("Indíce invalido!\n");
            return;
        }

        transactions.remove(index - 1);

        System.out.println("Transação removida!\n");
    }
}
