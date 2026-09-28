package org.example.dao;

import org.example.app.Conexao;
import org.example.model.Transacao;
import org.example.model.TransacaoMensal;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TransacaoDAO {
    public static ArrayList<Transacao> listarTransacoes() {
        ArrayList<Transacao> lista = new ArrayList<>();

        try (Connection connect = Conexao.connect()) {

            PreparedStatement stmt = connect.prepareStatement(
                    "SELECT * FROM transacoes"
            );

            ResultSet result = stmt.executeQuery();

            while (result.next()) {
                String descricao = result.getString(2);
                double valor = result.getDouble(3);
                String tipo = result.getString(4);
                LocalDate data = result.getDate(5).toLocalDate();
                Transacao t;

                if (tipo.equals("normal")) {
                    t = new Transacao(descricao, valor, valor >= 0);
                }
                else {
                    t = new TransacaoMensal(descricao, valor, valor >= 0, data.getMonthValue());
                }

                lista.add(t);
            }
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public static void adicionarTransacao(Transacao transacao) {
        try (Connection connect = Conexao.connect()) {
            PreparedStatement stmt = connect.prepareStatement(
                    "INSERT INTO transacoes(descricao, valor, tipo, data) VALUES (?, ?, ?, ?, ?)"
            );

            stmt.setString(1, transacao.getDescricao().get());
            stmt.setDouble(2, transacao.getValor().get());
            stmt.setString(3, transacao.getTipo());
            stmt.setDate(4, Date.valueOf(transacao.getData()));

            stmt.executeUpdate();
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
