package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.model.Transacao;
import org.example.utils.Navigation;
import org.example.utils.NavigationSingleton;

public class SaldoController {
    @FXML
    public Label labelTotal;

    @FXML
    public Label labelDespesas;

    @FXML
    public Label labelReceitas;

    public Navigation nav = NavigationSingleton.getInstance();

    @FXML
    public void initialize()
    {
        Double total = nav.getListaTransacoes()
                .stream()
                .map(t -> t.getValor() * (t.getTipo().equals("Despesa") ? -1 : 1))
                .reduce(0.0, Double::sum);

        Double despesas = nav.getListaTransacoes()
                .stream()
                .filter(transacao -> transacao.getTipo().equals("Despesa"))
                .map(Transacao::getValor)
                .reduce(0.0, Double::sum);

        Double receitas = nav.getListaTransacoes()
                .stream()
                .filter(transacao -> transacao.getTipo().equals("Receita"))
                .map(Transacao::getValor)
                .reduce(0.0, Double::sum);

        labelTotal.setText(String.format("R$ %.2f", total));
        labelDespesas.setText(String.format("R$ %.2f", despesas));
        labelReceitas.setText(String.format("R$ %.2f", receitas));
    }
}
