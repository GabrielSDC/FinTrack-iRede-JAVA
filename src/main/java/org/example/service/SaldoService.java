package org.example.service;

import org.example.model.Transacao;

import java.util.List;

public class SaldoService {
    public double total(List<? extends Transacao> lista)
    {
        return lista.stream()
                .map(Transacao::getValor)
                .reduce(0.0, Double::sum);
    }

    public double despesas(List<? extends Transacao> lista)
    {
        return lista.stream()
                .map(Transacao::getValor)
                .filter(valor -> valor < 0)
                .reduce(0.0, Double::sum);
    }

    public double receitas(List<? extends Transacao> lista)
    {
        return lista.stream()
            .map(Transacao::getValor)
            .filter(valor -> valor > 0)
            .reduce(0.0, Double::sum);
    }
}
