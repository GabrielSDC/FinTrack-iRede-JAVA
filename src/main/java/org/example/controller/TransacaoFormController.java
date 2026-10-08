package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.dao.TransacaoDAO;
import org.example.exception.EntradaInvalidaException;
import org.example.exception.ErroNoBancoException;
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

        String[] opcoes = {"Despesa", "Receita"};
        selectTipo.getItems().setAll(opcoes);

        if (transacaoSelecionada == null)
        {
            campoDescricao.setText("");
            dataPicker.setValue(LocalDate.now());
            campoValor.setText("");
            checkRecorrente.setSelected(false);
        }
        else
        {
            campoDescricao.setText(transacaoSelecionada.getDescricao());
            dataPicker.setValue(transacaoSelecionada.getData());
            campoValor.setText(String.valueOf(Math.abs(transacaoSelecionada.getValor())));
            selectTipo.getSelectionModel().select(transacaoSelecionada.getValor() < 0 ? "Despesa" : "Receita");
            checkRecorrente.setSelected(transacaoSelecionada instanceof TransacaoMensal);

            labelTitulo.setText("Editar Transacao");
            buttonAdicionar.setText("Salvar");
            buttonAdicionar.setOnAction(e -> { salvarTransacao(); });
        }
    }

    @FXML
    public void adicionarTransacao()
    {
        try {
            assertInvalidFields();

            double valor = Double.parseDouble(campoValor.getText().trim()) *
                    (selectTipo.getValue().equals("Despesa") ? -1 : 1);

            TransacaoDAO.adicionarTransacao(
                checkRecorrente.isSelected() ?
                    new TransacaoMensal(
                        campoDescricao.getText().trim(),
                        valor,
                        "recorrente",
                        dataPicker.getValue(),
                        dataPicker.getValue().getMonthValue()
                    )
                :
                    new Transacao(
                        campoDescricao.getText().trim(),
                        valor,
                        "normal",
                        dataPicker.getValue()
                    )
            );

            nav.telaListagem();
            nav.notification("Sucesso", "Transação adicionada!");
        }
        catch (EntradaInvalidaException e) {
            nav.notification("Atenção", e.getMessage());
        }
        catch (ErroNoBancoException e) {
            nav.notification("Erro", e.getMessage());
        }
    }

    @FXML
    public void salvarTransacao()
    {
        try {
            assertInvalidFields();

            double valor = Double.parseDouble(campoValor.getText().trim()) *
                    (selectTipo.getValue().equals("Despesa") ? -1 : 1);

            TransacaoDAO.atualizarTransacao(
                checkRecorrente.isSelected() ?
                    new TransacaoMensal(
                        transacaoSelecionada.getId(),
                        campoDescricao.getText().trim(),
                        valor,
                        "recorrente",
                        dataPicker.getValue(),
                        dataPicker.getValue().getMonthValue()
                    )
                :
                    new Transacao(
                        transacaoSelecionada.getId(),
                        campoDescricao.getText().trim(),
                        valor,
                        "normal",
                        dataPicker.getValue()
                    )
            );

            nav.telaListagem();
            nav.notification("Sucesso", "Transação salva!");
        }
        catch (EntradaInvalidaException e) {
            nav.notification("Atenção", e.getMessage());
        }
        catch (ErroNoBancoException e) {
            nav.notification("Erro", e.getMessage());
        }
    }

    @FXML
    public void cancelar()
    {
        nav.telaListagem();
    }

    public void assertInvalidFields()
    {
        if (campoDescricao.getText().trim().isEmpty()) {
            throw new EntradaInvalidaException("Descrição Inválida");
        }
        if (dataPicker.getValue().isAfter(LocalDate.now())) {
            throw new EntradaInvalidaException("Data Inválida, não pode ser no futuro");
        }
        if (!campoValor.getText().trim().matches("[0-9]*\\.?[0-9]{1,2}")) {
            throw new EntradaInvalidaException("Valor Inválido");
        }
        if (selectTipo.getSelectionModel().isEmpty()) {
            throw new EntradaInvalidaException("Selecione um tipo de transação");
        }
    }
}
