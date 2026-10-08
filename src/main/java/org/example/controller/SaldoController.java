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
                .map(Transacao::getValor)
                .reduce(0.0, Double::sum);

        Double despesas = nav.getListaTransacoes()
                .stream()
                .map(Transacao::getValor)
                .filter(valor -> valor < 0)
                .reduce(0.0, Double::sum);

        Double receitas = nav.getListaTransacoes()
                .stream()
                .map(Transacao::getValor)
                .filter(valor -> valor > 0)
                .reduce(0.0, Double::sum);

        labelTotal.setText(String.format("%sR$ %.2f", total < 0 ? "-" : "", Math.abs(total)));
        labelDespesas.setText(String.format("R$ %.2f", despesas * -1));
        labelReceitas.setText(String.format("R$ %.2f", receitas));
    }
}
