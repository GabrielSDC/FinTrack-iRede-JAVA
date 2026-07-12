package org.example.controller;

import org.example.model.Transacao;

import java.util.ArrayList;

public class FinTracker {
    ArrayList<Transacao> transactions = new ArrayList<>();

    public void addTransaction(Transacao transacao) {
        transactions.add(transacao);
        System.out.println("Transação adicionada com sucesso!");
    }

    public void listTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("Você ainda não realizou nenhuma transação!");
            return;
        }

        System.out.println("Data       | Valor         | Descrição");

        for (Transacao transacao : transactions) {
            System.out.printf("%s | %cR$%-10.2f | %s\n",
                    transacao.getData(),
                    transacao.isEhReceita() ? '+' : '-',
                    transacao.getValor(),
                    transacao.getDescricao()
            );
        }
    }

    public void showBalance() {
        double balance = 0;

        for (Transacao transacao : transactions) {
            balance += transacao.getValor() * (!transacao.isEhReceita() ? -1 : 1);
        }

        System.out.printf("Saldo total: %cR$%.2f", balance < 0 ? '-' : ' ', Math.abs(balance));
    }

    public void removeTransaction(int index) {
        if (transactions.isEmpty()) {
            System.out.println("Não há transações a serem removidas!");
            return;
        }

        if (index <= 0 || index > transactions.size()) {
            System.out.println("Indíce invalido!");
            return;
        }

        transactions.remove(index - 1);

        System.out.println("Transação removida!");
    }
}
