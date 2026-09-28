package org.example.controller;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.dao.TransacaoDAO;
import org.example.model.Transacao;

import java.time.LocalDate;

public class TransactionTableController {
    @FXML
    public TableView<Transacao> tableTransactions = new TableView<>();

    @FXML
    public TableColumn<Transacao, LocalDate> date;

    @FXML
    public TableColumn<Transacao, Double> value;

    @FXML
    public TableColumn<Transacao, String> description;

    private final ObservableList<Transacao> listaTransacoes = FXCollections.observableArrayList();

    private Transacao transacaoSelect = null;

    @FXML
    public void initialize() {
        date.setCellValueFactory(new PropertyValueFactory<>("data"));
        value.setCellValueFactory(new PropertyValueFactory<>("valor"));
        description.setCellValueFactory(new PropertyValueFactory<>("descricao"));

        listaTransacoes.setAll(TransacaoDAO.listarTransacoes());
        tableTransactions.setItems(listaTransacoes);

        tableTransactions.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo)-> {
            transacaoSelect = novo;
        });
    }
}
