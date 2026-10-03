package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.dao.TransacaoDAO;
import org.example.model.Transacao;
import org.example.model.TransacaoMensal;
import org.example.utils.Navigation;
import org.example.utils.NavigationSingleton;

import java.time.LocalDate;

public class TransacaoFormController {
    @FXML
    public TextField campoDescricao;

    @FXML
    public TextField campoValor;

    @FXML
    public DatePicker dataPicker;

    @FXML
    public ChoiceBox<String> selectTipo;

    @FXML
    public CheckBox checkRecorrente;

    @FXML
    public Label labelTitulo;

    @FXML
    public Button buttonAdicionar;

    protected Navigation nav = NavigationSingleton.getInstance();

    protected Transacao transacaoSelecionada;

    @FXML
    public void initialize()
    {
        transacaoSelecionada = nav.getTransacaoSelecionada();
        System.out.println(transacaoSelecionada);

        String[] opcoes = {"Despesa", "Receita"};
        selectTipo.getItems().setAll(opcoes);

        if (transacaoSelecionada == null)
        {
            campoDescricao.setText(null);
            dataPicker.setValue(LocalDate.now());
            campoValor.setText(null);
            selectTipo.setSelectionModel(null);
            checkRecorrente.setSelected(false);
        }
        else
        {
            campoDescricao.setText(transacaoSelecionada.getDescricao());
            dataPicker.setValue(transacaoSelecionada.getData());
            campoValor.setText(String.valueOf(transacaoSelecionada.getValor()));
            selectTipo.getSelectionModel().select(transacaoSelecionada.getTipo());
            checkRecorrente.setSelected(transacaoSelecionada instanceof TransacaoMensal);

            labelTitulo.setText("Atualizar Transacao");
            buttonAdicionar.setText("Salvar");
            buttonAdicionar.setOnAction(e -> { salvarTransacao(); });
        }
    }

    @FXML
    public void adicionarTransacao()
    {
        TransacaoDAO.adicionarTransacao(
            checkRecorrente.isSelected() ?
                new TransacaoMensal(
                    campoDescricao.getText().trim(),
                    Double.parseDouble(campoValor.getText().trim()),
                    selectTipo.getValue(),
                    dataPicker.getValue().getMonthValue()
                )
            :
                new Transacao(
                    campoDescricao.getText().trim(),
                    Double.parseDouble(campoValor.getText().trim()),
                    selectTipo.getValue()
                )
        );

        nav.telaListagem();
    }

    @FXML
    public void salvarTransacao() {
        TransacaoDAO.atualizarTransacao(
            checkRecorrente.isSelected() ?
                new TransacaoMensal(
                    campoDescricao.getText().trim(),
                    Double.parseDouble(campoValor.getText().trim()),
                    selectTipo.getValue(),
                    dataPicker.getValue(),
                    dataPicker.getValue().getMonthValue(),
                    transacaoSelecionada.getId()
                )
            :
                new Transacao(
                    campoDescricao.getText().trim(),
                    Double.parseDouble(campoValor.getText().trim()),
                    selectTipo.getValue(),
                    dataPicker.getValue(),
                    transacaoSelecionada.getId()
                )
        );

        nav.telaListagem();
    }
}
