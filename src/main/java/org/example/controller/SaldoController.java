package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.model.Transacao;
import org.example.service.SaldoService;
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

    public SaldoService service = new SaldoService();

    @FXML
    public void initialize()
    {
        double total = service.total(nav.getListaTransacoes());
        double despesas = service.despesas(nav.getListaTransacoes());
        double receitas = service.receitas(nav.getListaTransacoes());

        labelTotal.setText(String.format("%sR$ %.2f", total < 0 ? "-" : "", Math.abs(total)));
        labelDespesas.setText(String.format("R$ %.2f", Math.abs(despesas)));
        labelReceitas.setText(String.format("R$ %.2f", receitas));
    }
}
