package org.example.model;

import javafx.beans.property.SimpleIntegerProperty;

public class TransacaoMensal extends Transacao {
    protected SimpleIntegerProperty mes;

    private final String[] months = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

    public TransacaoMensal() {
        super();
    }

    public TransacaoMensal(String descricao, double valor, boolean ehReceita, int mes) {
        super(descricao, valor, ehReceita);
        this.mes = new SimpleIntegerProperty(mes);
    }

    @Override
    public String toString() {
        return String.format("%s - %s", super.toString(), months[mes.get() - 1]);
    }

    @Override
    public String getTipo() {
        return "recorrente";
    }
}