package org.example.dao;

import org.example.app.Conexao;
import org.example.model.Transacao;
import org.example.model.TransacaoMensal;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TransacaoDAO {
    public static ArrayList<Transacao> listarTransacoes()
    {
        ArrayList<Transacao> lista = new ArrayList<>();

        try (Connection connect = Conexao.connect()) {
            PreparedStatement stmt = connect.prepareStatement(
                    "SELECT * FROM transacoes"
            );

            ResultSet result = stmt.executeQuery();

            while (result.next()) {
                int id = result.getInt(1);
                String descricao = result.getString(2);
                double valor = result.getDouble(3);
                String tipo = result.getString(4);
                LocalDate data = result.getDate(5).toLocalDate();
                Transacao t;

                if (tipo.equals("normal")) {
                    t = new Transacao(descricao, valor, tipo, data, id);
                }
                else {
                    t = new TransacaoMensal(descricao, valor, tipo, data, data.getMonthValue(), id);
                }

                lista.add(t);
            }
            return lista;
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public static void adicionarTransacao(Transacao transacao)
    {
        try (Connection connect = Conexao.connect()) {
            PreparedStatement stmt = connect.prepareStatement(
                    "INSERT INTO transacoes(descricao, valor, tipo, data) VALUES (?, ?, ?, ?)"
            );

            stmt.setString(1, transacao.getDescricao());
            stmt.setDouble(2, transacao.getValor());
            stmt.setString(3, transacao.getTipo());
            stmt.setDate(4, Date.valueOf(transacao.getData()));

            stmt.executeUpdate();
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void atualizarTransacao(Transacao transacao)
    {
        try (Connection connect = Conexao.connect()) {
            PreparedStatement stmt = connect.prepareStatement(
                    "UPDATE transacoes SET descricao = ?, valor = ?, tipo = ?, data = ? WHERE id = ?"
            );

            stmt.setString(1, transacao.getDescricao());
            stmt.setDouble(2, transacao.getValor());
            stmt.setString(3, transacao.getTipo());
            stmt.setDate(4, Date.valueOf(transacao.getData()));
            stmt.setInt(5, transacao.getId());

            stmt.executeUpdate();
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void removerTransacao(Transacao transacao)
    {
        try (Connection connect = Conexao.connect()) {
            PreparedStatement stmt = connect.prepareStatement(
                    "DELETE FROM transacoes WHERE id = ?"
            );

            stmt.setInt(1, transacao.getId());

            stmt.executeUpdate();
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
