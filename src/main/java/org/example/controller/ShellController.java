package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import org.example.utils.Navigation;
import org.example.utils.NavigationSingleton;

public class ShellController {
    @FXML
    public StackPane content;

    protected Navigation nav = NavigationSingleton.getInstance();

    @FXML
    public void initialize() {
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
