package org.example.dao;

import org.example.utils.Conexao;
import org.example.exception.ErroNoBancoException;
import org.example.model.Transacao;
import org.example.model.TransacaoMensal;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransacaoDAO  {
    public static ArrayList<Transacao> listarTransacoes() throws ErroNoBancoException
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
                    t = new Transacao(id, descricao, valor, tipo, data);
                }
                else {
                    t = new TransacaoMensal(id, descricao, valor, tipo, data, data.getMonthValue());
                }

                lista.add(t);
            }

            return lista;
        }
        catch (SQLException e) {
            throw new ErroNoBancoException("Erro ao listar transaçoes");
        }
    }

    public static int adicionarTransacao(Transacao transacao) throws ErroNoBancoException
    {
        try (Connection connect = Conexao.connect()) {
            PreparedStatement stmt = connect.prepareStatement(
                    "INSERT INTO transacoes(descricao, valor, tipo, data) VALUES (?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );

            stmt.setString(1, transacao.getDescricao());
            stmt.setDouble(2, transacao.getValor());
            stmt.setString(3, transacao.getTipo());
            stmt.setDate(4, Date.valueOf(transacao.getData()));

            return stmt.executeUpdate();
        }
        catch (SQLException e) {
            throw new ErroNoBancoException("Erro ao adicionar transação");
        }
    }

    public static void atualizarTransacao(Transacao transacao) throws ErroNoBancoException
    {
        try (Connection connect = Conexao.connect()) {
            PreparedStatement stmt = connect.prepareStatement(
                    "UPDATE transacoes SET descricao = ?, valor = ?, tipo = ?, data = ? WHERE id = ?"
            );

            stmt.setString(1, transacao.getDescricao());
            stmt.setDouble(2, transacao.getValor());
            stmt.setString(3, transacao.getTipo());
            stmt.setDate(   4, Date.valueOf(transacao.getData()));
            stmt.setInt(5, transacao.getId());

            stmt.executeUpdate();
        }
        catch (SQLException e) {
            throw new ErroNoBancoException("Erro ao atualizar transação");
        }
    }

    public static void removerTransacao(Transacao transacao) throws ErroNoBancoException
    {
        try (Connection connect = Conexao.connect()) {
            PreparedStatement stmt = connect.prepareStatement(
                    "DELETE FROM transacoes WHERE id = ?"
            );

            stmt.setInt(1, transacao.getId());

            stmt.executeUpdate();
        }
        catch (SQLException e) {
            throw new ErroNoBancoException("Erro ao remover transação");
        }
    }

    public static Transacao getTransacaoById(int id) throws ErroNoBancoException
    {
        try (Connection connect = Conexao.connect()) {
            PreparedStatement stmt = connect.prepareStatement(
                    "SELECT * FROM transacoes WHERE id = ?"
            );

            stmt.setInt(1, id);

            ResultSet res = stmt.executeQuery();
            res.next();

            return res.getString(4).equals("normal") ?
                    new Transacao(
                            res.getInt(1),
                            res.getString(2),
                            res.getDouble(3),
                            res.getString(4),
                            res.getDate(5).toLocalDate()
                    )
                :
                    new TransacaoMensal(
                            res.getInt(1),
                            res.getString(2),
                            res.getDouble(3),
                            res.getString(4),
                            res.getDate(5).toLocalDate(),
                            res.getDate(5).toLocalDate().getMonthValue()
                    );
        }
        catch (SQLException e) {
            throw new ErroNoBancoException("Erro ao obter transação");
        }
    }

    public static void limparBase()
    {
        try (Connection connect = Conexao.connect()) {
            connect.createStatement().execute("DELETE FROM transacoes");
            connect.createStatement().execute("ALTER TABLE transacoes auto_increment = 1");
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
