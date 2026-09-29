package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import org.example.dao.TransacaoDAO;
import org.example.model.Transacao;

public class NewTransactionController {
    @FXML
    public TextField campoDescricao;

    @FXML
    public TextField campoValor;

    @FXML
    public ChoiceBox<String> selectTipo;

    @FXML
    public CheckBox checkRecorrente;

    @FXML
    public Button buttonAdicionar;

    @FXML
    public void initialize()
    {
        String[] opcoes = {"Despesa", "Receita"};
        selectTipo.getItems().setAll(opcoes);
    }

    @FXML
    public void adicionarTransacao() {
        TransacaoDAO.adicionarTransacao(new Transacao(
                campoDescricao.getText().trim(),
                Double.parseDouble(campoValor.getText().trim()),
                selectTipo.getValue()
        ));
    }
}
