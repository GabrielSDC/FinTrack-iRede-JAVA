package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.dao.TransacaoDAO;
import org.example.exception.ErroNoBancoException;
import org.example.model.Transacao;
import org.example.model.TransacaoMensal;
import org.example.service.TransacaoService;
import org.example.utils.Navigation;
import org.example.utils.NavigationSingleton;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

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

    protected Navigation nav = NavigationSingleton.getInstance();

    protected TransacaoService service = new TransacaoService();

    @FXML
    public void initialize() {
        date.setCellValueFactory(new PropertyValueFactory<>("data"));
        date.setCellFactory(column -> new TableCell<>() {
            private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            @Override
            protected void updateItem(LocalDate item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                }
                else {
                    setText(formatter.format(item));
                }
            }
        });

        value.setCellValueFactory(new PropertyValueFactory<>("valor"));
        value.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                }
                else {
                    setText(String.format("%cR$ %.2f", item < 0 ? '-' : '+', Math.abs(item)));
                }
            }
        });

        description.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        description.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                }

                Transacao transacao = getTableRow() != null ? getTableRow().getItem() : null;

                if (transacao instanceof TransacaoMensal) {
                    setText(String.format("%s - %s", ((TransacaoMensal) transacao).getMesEscrito(), item));
                } else {
                    setText(item);
                    setStyle("");
                }
            }
        });

        tableTransactions.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(Transacao item, boolean empty) {
                super.updateItem(item, empty);

                getStyleClass().removeAll("row-negative", "row-positive");

                if (!empty && item != null) {
                    getStyleClass().add(item.getValor() < 0 ? "row-negative" : "row-positive");
                }
            }
        });

        try {
            nav.getListaTransacoes().setAll(service.listarTransacoes());
        }
        catch (ErroNoBancoException e) {
            nav.notification("Erro", e.getMessage());
        }

        tableTransactions.setItems(nav.getListaTransacoes());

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
        confirmation.setTitle("Atenção");
        confirmation.setHeaderText("Deletar transação \"" + nav.getTransacaoSelecionada().getDescricao() + "\"?");
        confirmation.setContentText("Essa ação não pode ser desfeita!");

        ButtonType cancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);
        ButtonType confirmar = new ButtonType("Remover", ButtonBar.ButtonData.OK_DONE);

        confirmation.getDialogPane().getButtonTypes().add(confirmar);
        confirmation.getDialogPane().getButtonTypes().add(cancelar);

        confirmation
            .showAndWait()
            .filter(response -> response.getButtonData() == ButtonBar.ButtonData.OK_DONE)
            .ifPresent(response -> {
                try {
                    service.removerTransacao(nav.getListaTransacoes(), nav.getTransacaoSelecionada());
                    nav.notification("Sucesso", "Transação removida!");
                }
                catch (ErroNoBancoException e) {
                    nav.notification("Erro", e.getMessage());
                }
            });
    }
}
