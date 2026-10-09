package org.example.service;

import org.example.dao.TransacaoDAO;
import org.example.exception.EntradaInvalidaException;
import org.example.exception.ErroNoBancoException;
import org.example.model.Transacao;
import org.example.model.TransacaoMensal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransacaoService {
    public Transacao atualizarTransacao(
            int id, String descricao, String valorS, String tipo, LocalDate data, boolean recorrente
        ) throws ErroNoBancoException, EntradaInvalidaException
    {
        assertValidValues(descricao, valorS, tipo, data);
        assertValidId(id);

        double valor = Double.parseDouble(valorS.trim()) *
                (tipo.equals("Despesa") ? -1 : 1);

        Transacao transacao = recorrente ?
            new TransacaoMensal(id, descricao.trim(), valor, "recorrente", data, data.getMonthValue())
                :
            new Transacao(id, descricao.trim(), valor, "normal", data);

        TransacaoDAO.atualizarTransacao(transacao);

        return transacao;
    }

    public Transacao adicionarTransacao(
            String descricao, String valorS, String tipo, LocalDate data, boolean recorrente
        ) throws ErroNoBancoException, EntradaInvalidaException
    {
        assertValidValues(descricao, valorS, tipo, data);

        double valor = Double.parseDouble(valorS.trim()) *
                (tipo.equals("Despesa") ? -1 : 1);

        Transacao transacao = recorrente ?
            new TransacaoMensal(descricao.trim(), valor, "recorrente", data, data.getMonthValue())
                :
            new Transacao(descricao.trim(), valor, "normal", data);

        int id = TransacaoDAO.adicionarTransacao(transacao);
        transacao.setId(id);

        return transacao;
    }

    public void assertValidValues(String descricao, String valor, String tipo, LocalDate data)
    {
        if (descricao.isBlank()) {
            throw new EntradaInvalidaException("Descrição Inválida");
        }
        if (data.isAfter(LocalDate.now())) {
            throw new EntradaInvalidaException("Data Inválida, não pode ser no futuro");
        }
        if (!valor.trim().matches("[0-9]*\\.?[0-9]{1,2}")) {
            throw new EntradaInvalidaException("Valor Inválido");
        }
        if (tipo.isBlank()) {
            throw new EntradaInvalidaException("Selecione um tipo de transação");
        }
        if (!tipo.equals("Despesa") && !tipo.equals("Receita")) {
            throw new EntradaInvalidaException(tipo + ": Tipo Inválido");
        }
    }

    public List<Transacao> listarTransacoes() throws ErroNoBancoException
    {
        return TransacaoDAO.listarTransacoes();
    }

    public void removerTransacao(List<? super Transacao> lista, Transacao transacao) throws ErroNoBancoException
    {
        TransacaoDAO.removerTransacao(transacao);
        lista.remove(transacao);
    }

    public void assertValidId(int id) throws ErroNoBancoException
    {
        Transacao t = TransacaoDAO.getTransacaoById(id);

        if (t == null)
        {
            throw new ErroNoBancoException();
        }
    }
}
