package org.example.model;

import java.time.LocalDate;

public class Transacao {
    protected String descricao;
    protected double valor;
    protected boolean ehReceita;
    protected LocalDate data;

    public Transacao() {}

    public Transacao(String descricao, double valor, boolean ehReceita) {
        this.descricao = descricao;
        this.valor = valor;
        this.ehReceita = ehReceita;
        this.data = LocalDate.now();
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public boolean isEhReceita() {
        return ehReceita;
    }

    public void setEhReceita(boolean ehReceita) {
        this.ehReceita = ehReceita;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return String.format("%cR$ %-10.2f | %s", ehReceita ? '+' : '-', valor, descricao);
    }
}
