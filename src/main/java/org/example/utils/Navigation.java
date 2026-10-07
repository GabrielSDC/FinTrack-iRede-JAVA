package org.example.utils;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import org.controlsfx.control.Notifications;
import org.example.app.Main;
import org.example.model.Transacao;

import java.net.URL;

public class Navigation {
    private StackPane content;
    private Transacao transacaoSelecionada = null;
    private final ObservableList<Transacao> listaTransacoes = FXCollections.observableArrayList();

    public Navigation() {}

    public void setContent(StackPane content) {
        this.content = content;
    }

    public void setTransacaoSelecionada(Transacao transacaoSelecionada) {
        this.transacaoSelecionada = transacaoSelecionada;
    }

    public Transacao getTransacaoSelecionada() {
        return transacaoSelecionada;
    }

    public ObservableList<Transacao> getListaTransacoes() {
        return listaTransacoes;
    }

    private void loadPage(String page)
    {
        try {
            URL url = Main.class.getResource(page + ".fxml");
            FXMLLoader loader = new FXMLLoader(url);
            Parent tela = loader.load();

            content.getChildren().setAll(tela);
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void telaForm()
    {
        loadPage("transacao-form-view");
    }

    public void telaListagem()
    {
        loadPage("transacao-table-view");
    }

    public void telaSaldo()
    {
        loadPage("saldo-view");
    }

    public void notification(String title, String message)
    {
        Notifications.create()
                .title(title)
                .text(message)
                .position(Pos.TOP_RIGHT)
                .showInformation();
    }
}
