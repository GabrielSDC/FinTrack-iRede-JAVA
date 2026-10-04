package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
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

    @FXML
    public Button buttonEditar;

    @FXML
    public Button buttonRemover;

    private final ObservableList<Transacao> listaTransacoes = FXCollections.observableArrayList();

    protected Navigation nav = NavigationSingleton.getInstance();

    @FXML
    public void initialize() {
        date.setCellValueFactory(new PropertyValueFactory<>("data"));
        value.setCellValueFactory(new PropertyValueFactory<>("valor"));
        description.setCellValueFactory(new PropertyValueFactory<>("descricao"));

        listaTransacoes.setAll(TransacaoDAO.listarTransacoes());
        tableTransactions.setItems(listaTransacoes);

        buttonEditar.setDisable(true);
        buttonRemover.setDisable(true);

        tableTransactions.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo)-> {
            nav.setTransacaoSelecionada(novo);
            buttonEditar.setDisable(novo == null);
            buttonRemover.setDisable(novo == null);
        });
    }

    @FXML
    public void atualizarTransacao()
    {
        nav.telaForm();
    }

    @FXML
    public void removerTransacao()
    {
        Dialog<ButtonType> confirmation = new Dialog<>();
        confirmation.setTitle("Remover transação?");
        confirmation.setContentText("Essa ação não pode ser desfeita!");

        ButtonType cancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);
        ButtonType confirmar = new ButtonType("Remover", ButtonBar.ButtonData.OK_DONE);

        confirmation.getDialogPane().getButtonTypes().add(cancelar);
        confirmation.getDialogPane().getButtonTypes().add(confirmar);

        confirmation
            .showAndWait()
            .filter(response -> response.getButtonData() == ButtonBar.ButtonData.OK_DONE)
            .ifPresent(response -> {
                TransacaoDAO.removerTransacao(nav.getTransacaoSelecionada());
                listaTransacoes.remove(nav.getTransacaoSelecionada());
            });
    }
}
