package org.example.service;

import org.example.dao.TransacaoDAO;
import org.example.model.Transacao;
import org.junit.jupiter.api.*;

import java.time.LocalDate;

public class SaldoServiceTest {
    private SaldoService saldoService;
    private TransacaoService transacaoService;

    @BeforeAll
    public static void reseta()
    {
        TransacaoDAO.limparBase();
    }

    @BeforeEach
    public void iniciar()
    {
        saldoService = new SaldoService();
        transacaoService = new TransacaoService();
    }

    @AfterEach
    public void finalizar()
    {
        saldoService = null;
        transacaoService = null;
        TransacaoDAO.limparBase();
    }

    @Test
    public void calculaSaldo()
    {
        Assertions.assertDoesNotThrow(() -> {
            Transacao t1 = transacaoService.adicionarTransacao(
                    "compra", "5.5", "Despesa", LocalDate.now(), false
            );
            Transacao t2 = transacaoService.adicionarTransacao(
                    "compra", "10.0", "Despesa", LocalDate.now(), false
            );
            Transacao t3 = transacaoService.adicionarTransacao(
                    "compra", "20", "Receita", LocalDate.now(), false
            );

            Assertions.assertEquals(4.5, saldoService.total(transacaoService.listarTransacoes()));
        });
    }

    @Test
    public void calculaDespesas()
    {
        Assertions.assertDoesNotThrow(() -> {
            Transacao t1 = transacaoService.adicionarTransacao(
                    "compra", "5.5", "Despesa", LocalDate.now(), false
            );
            Transacao t2 = transacaoService.adicionarTransacao(
                    "compra", "10.0", "Despesa", LocalDate.now(), false
            );
            Transacao t3 = transacaoService.adicionarTransacao(
                    "compra", "20", "Receita", LocalDate.now(), false
            );

            Assertions.assertEquals(-15.5, saldoService.despesas(transacaoService.listarTransacoes()));
        });
    }

    @Test
    public void calculaReceita()
    {
        Assertions.assertDoesNotThrow(() -> {
            Transacao t1 = transacaoService.adicionarTransacao(
                    "compra", "5.5", "Despesa", LocalDate.now(), false
            );
            Transacao t2 = transacaoService.adicionarTransacao(
                    "compra", "10.0", "Receita", LocalDate.now(), false
            );
            Transacao t3 = transacaoService.adicionarTransacao(
                    "compra", "20", "Receita", LocalDate.now(), false
            );

            Assertions.assertEquals(30, saldoService.receitas(transacaoService.listarTransacoes()));
        });
    }
}
