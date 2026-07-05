package org.example.controller;

import org.example.model.Transacao;

import java.util.ArrayList;

public class FinTracker {
    ArrayList<Transacao> transactions = new ArrayList<>();

    public void addTransacion(Transacao transacao) {
        transactions.add(transacao);
        System.out.println("Transação adicionada com sucesso!");
    }

    public void listTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("Você ainda não realizou nenhuma transação!");
            return;
        }

        System.out.println("Data      | Valor       | Descrição");

        for (Transacao transacao : transactions) {
            System.out.println(
                    transacao.getData() + " | " +
                    (transacao.isEhReceita() ? "+" : "-") +
                    transacao.getValor() + " | " +
                    transacao.getDescricao()
            );
        }
    }

    public void showBalance() {
        double balance = 0;

        for (Transacao transacao : transactions) {
            balance += transacao.getValor() * (!transacao.isEhReceita() ? -1 : 1);
        }

        System.out.println("Saldo total: R$" + balance);
    }

    public void removeTransaction(int index) {
        if (index <= 0 || index > transactions.size()) {
            System.out.println("Indíce invalido!");
            return;
        }

        transactions.remove(index - 1);
    }
}
