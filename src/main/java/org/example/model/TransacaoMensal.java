package org.example.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

import java.time.LocalDate;

public class TransacaoMensal extends Transacao {
    protected int mes;

    private final String[] months = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

    public TransacaoMensal() {
        super();
    }

    public TransacaoMensal(String descricao, double valor, String tipo, int mes) {
        super(descricao, valor, tipo);
        this.mes = mes;
    }

    public TransacaoMensal(String descricao, double valor, String tipo, LocalDate data, int mes, int id) {
        super(descricao, valor, tipo, data, id);
        this.mes = mes;
    }

    public int getMes()
    {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    @Override
    public String toString() {
        return String.format("%s - %s", super.toString(), months[mes - 1]);
    }

    @Override
    public String getTipo() {
        return "recorrente";
    }
}