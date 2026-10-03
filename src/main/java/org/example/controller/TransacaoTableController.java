package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.dao.TransacaoDAO;
import org.example.model.Transacao;
import org.example.utils.Navigation;
import org.example.utils.NavigationSingleton;

import java.time.LocalDate;

public class TransacaoTableController {
    @FXML
    public TableView<Transacao> tableTransactions = new TableView<>();

    @FXML
    public TableColumn<Transacao, LocalDate> date;

    @FXML
    public TableColumn<Transacao, Double> value;

    @FXML
    public TableColumn<Transacao, String> description;

    private final ObservableList<Transacao> listaTransacoes = FXCollections.observableArrayList();

    private Transacao transacaoSelecionada = null;

    protected Navigation nav = NavigationSingleton.getInstance();

    @FXML
    public void initialize() {
        date.setCellValueFactory(new PropertyValueFactory<>("data"));
        value.setCellValueFactory(new PropertyValueFactory<>("valor"));
        description.setCellValueFactory(new PropertyValueFactory<>("descricao"));

        listaTransacoes.setAll(TransacaoDAO.listarTransacoes());
        tableTransactions.setItems(listaTransacoes);

        tableTransactions.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo)-> {
            transacaoSelecionada = novo;
        });
    }

    @FXML
    public void atualizarTransacao()
    {
        nav.setTransacaoSelecionada(transacaoSelecionada);
        nav.telaForm();
    }
}
