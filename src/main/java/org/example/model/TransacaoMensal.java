package org.example.model;

public class TransacaoMensal extends Transacao {
    protected int mes;

    public TransacaoMensal() {
        super();
    }

    public TransacaoMensal(String descricao, double valor, boolean ehReceita, int mes) {
        super(descricao, valor, ehReceita);
        this.mes = mes;
    }

    @Override
    public String toString() {
        String[] months = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
                "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};
        return String.format("%s - %s", super.toString(), months[mes - 1]);
    }
}