package org.example.model;

import javafx.beans.property.*;

import java.time.LocalDate;

public class Transacao {
    protected int id = 0;
    protected StringProperty descricao = new SimpleStringProperty();
    protected DoubleProperty valor = new SimpleDoubleProperty();
    protected StringProperty tipo = new SimpleStringProperty();
    protected ObjectProperty<LocalDate> data = new SimpleObjectProperty<>();

    public Transacao() {}

    public Transacao(String descricao, double valor, String tipo, LocalDate data) {
        this.descricao.set(descricao);
        this.valor.set(valor);
        this.tipo.set(tipo);
        this.data.set(data);
    }

    public Transacao(int id, String descricao, double valor, String tipo, LocalDate data) {
        this.id = id;
        this.descricao.set(descricao);
        this.valor.set(valor);
        this.tipo.set(tipo);
        this.data.set(data);
    }

    public int getId() { return id; }

    public void setId(int id) {
        this.id = id;
    }

    public StringProperty descricaoProperty() { return descricao; }

    public String getDescricao() { return descricao.get(); }

    public void setDescricao(String descricao) {
        this.descricao.set(descricao);
    }

    public DoubleProperty valorProperty() { return valor; }

    public double getValor() {
        return valor.get();
    }

    public void setValor(double valor) {
        this.valor.set(valor);
    }

    public StringProperty tipoProperty() { return tipo; }

    public String getTipo() {
        return tipo.get();
    }

    public void setTipo(String tipo) {
        this.tipo.set(tipo);
    }

    public ObjectProperty<LocalDate> dataProperty() { return data; }

    public LocalDate getData() {
        return data.get();
    }

    public void setData(LocalDate data) {
        this.data.set(data);
    }

    @Override
    public String toString() {
        return String.format("%cR$ %-10.2f | %s, %d", tipo.get().equals("receita") ? '+' : '-', valor.get(), descricao.get(), id);
    }
}
