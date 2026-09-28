package org.example.model;

import javafx.beans.property.*;

import java.time.LocalDate;

public class Transacao {
    protected SimpleStringProperty descricao;
    protected SimpleDoubleProperty valor;
    protected SimpleBooleanProperty ehReceita;
    protected LocalDate data;

    public Transacao() {}

    public Transacao(String descricao, double valor, boolean ehReceita) {
        this.descricao = new SimpleStringProperty(descricao);
        this.valor = new SimpleDoubleProperty(valor);
        this.ehReceita = new SimpleBooleanProperty(ehReceita);
        this.data = LocalDate.now();
    }

    public SimpleStringProperty getDescricao() { return descricao; }

    public void setDescricao(String descricao) {
        this.descricao = new SimpleStringProperty(descricao);
    }

    public SimpleDoubleProperty getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = new SimpleDoubleProperty(valor);
    }

    public SimpleBooleanProperty isEhReceita() {
        return ehReceita;
    }

    public void setEhReceita(boolean ehReceita) {
        this.ehReceita = new SimpleBooleanProperty(ehReceita);
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return String.format("%cR$ %-10.2f | %s", ehReceita.get() ? '+' : '-', valor.get(), descricao.get());
    }

    public String getTipo() {
        return "normal";
    }
}
