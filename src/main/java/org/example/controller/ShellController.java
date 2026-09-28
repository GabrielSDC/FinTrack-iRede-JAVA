package org.example.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import org.example.app.Main;

import java.net.URL;

public class ShellController {
    @FXML
    public StackPane content;

    @FXML
    public void initialize() {
        setContent("transaction-table-view");
    }

    private void setContent(String page) {
        try {
            URL url = Main.class.getResource(page + ".fxml");
            Parent tela = FXMLLoader.load(url);
            System.out.println(tela);
            content.getChildren().setAll(tela);
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void telaListagem(ActionEvent actionEvent) {
        setContent("transaction-table-view");
    }

    @FXML
    public void telaAdicionar(ActionEvent actionEvent) {
        setContent("new-transaction-view");
    }

    @FXML
    public void telaSaldo(ActionEvent actionEvent) {
        setContent("saldo-view");
    }
}
