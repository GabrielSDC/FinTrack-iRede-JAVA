package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import org.example.utils.Navigation;
import org.example.utils.NavigationSingleton;

public class ShellController {
    @FXML
    public StackPane content;

    @FXML
    public Button buttonNavTransacoes;

    @FXML
    public Button buttonNavAdicionar;

    @FXML
    public Button buttonNavSaldo;

    protected Navigation nav = NavigationSingleton.getInstance();

    @FXML
    public void initialize() {
        buttonNavTransacoes.getStyleClass().setAll("button-nav");
        buttonNavAdicionar.getStyleClass().setAll("button-nav");
        buttonNavSaldo.getStyleClass().setAll("button-nav");

        nav.setContent(content);
        telaListagem();
    }

    @FXML
    public void telaListagem() {
        nav.telaListagem();
    }

    @FXML
    public void telaAdicionar() {
        nav.setTransacaoSelecionada(null);
        nav.telaForm();
    }

    @FXML
    public void telaSaldo() {
        nav.telaSaldo();
    }
}
