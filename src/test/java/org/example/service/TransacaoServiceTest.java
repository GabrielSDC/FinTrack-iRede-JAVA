package org.example.service;

import org.example.dao.TransacaoDAO;
import org.example.exception.EntradaInvalidaException;
import org.example.exception.ErroNoBancoException;
import org.example.model.Transacao;
import org.example.model.TransacaoMensal;
import org.junit.jupiter.api.*;

import java.time.LocalDate;

public class TransacaoServiceTest {
    private TransacaoService service;

    @BeforeAll
    public static void reseta()
    {
        TransacaoDAO.limparBase();
    }

    @BeforeEach
    public void iniciar()
    {
        service = new TransacaoService();
    }

    @AfterEach
    public void finalizar()
    {
        service = null;
        TransacaoDAO.limparBase();
    }


    @Test
    public void adicionaTransacoes()
    {
        Assertions.assertDoesNotThrow(() -> {
            LocalDate time = LocalDate.now();
            Transacao t = service.adicionarTransacao(
                    "compra", "8.5", "Despesa", time, true
            );

            Assertions.assertInstanceOf(TransacaoMensal.class, t);
            Assertions.assertEquals("compra", t.getDescricao());
            Assertions.assertEquals(-8.5, t.getValor());
            Assertions.assertEquals(time, t.getData());
            Assertions.assertEquals("recorrente", t.getTipo());
        });
    }

    @Test
    public void naoAdicionarComNomeVazio()
    {
        Assertions.assertThrows(EntradaInvalidaException.class, () -> {
            Transacao t1 = service.adicionarTransacao(
                    "", "8.5", "Despesa", LocalDate.now(), false
            );
        });
    }

    @Test
    public void naoAdicionarComValorInvalido()
    {
        Assertions.assertThrows(EntradaInvalidaException.class, () -> {
            Transacao t1 = service.adicionarTransacao(
                    "compra", "", "Despesa", LocalDate.now(), false
            );
        });

        Assertions.assertThrows(EntradaInvalidaException.class, () -> {
            Transacao t1 = service.adicionarTransacao(
                    "compra", "-10.5", "Despesa", LocalDate.now(), false
            );
        });

        Assertions.assertThrows(EntradaInvalidaException.class, () -> {
            Transacao t1 = service.adicionarTransacao(
                    "compra", "abc", "Despesa", LocalDate.now(), false
            );
        });
    }

    @Test
    public void naoAdicionarComTipoInvalido()
    {
        Assertions.assertThrows(EntradaInvalidaException.class, () -> {
            Transacao t1 = service.adicionarTransacao(
                    "compra", "10.5", "", LocalDate.now(), false
            );
        });

        Assertions.assertThrows(EntradaInvalidaException.class, () -> {
            Transacao t1 = service.adicionarTransacao(
                    "compra", "10.5", "despesa", LocalDate.now(), false
            );
        });
    }

    @Test
    public void editaTransacoes()
    {
        Assertions.assertDoesNotThrow(() -> {
            LocalDate time1 = LocalDate.now();
            Transacao t1 = service.adicionarTransacao(
                    "compra", "8.5", "Despesa", time1, false
            );

            LocalDate time2 = LocalDate.now();
            Transacao t2 = service.atualizarTransacao(
                    t1.getId(), "salario", "100.99", "Receita", time2, true
            );

            Assertions.assertEquals(t1.getId(), t2.getId());
            Assertions.assertEquals("salario", t2.getDescricao());
            Assertions.assertEquals(100.99, t2.getValor());
            Assertions.assertEquals(time2, t2.getData());
            Assertions.assertEquals("recorrente", t2.getTipo());
        });
    }

    @Test
    public void naoEditaComIdInvalido() {
        Assertions.assertThrows(ErroNoBancoException.class, () -> {
            LocalDate time1 = LocalDate.now();
            Transacao t1 = service.adicionarTransacao(
                    "compra", "8.5", "Despesa", time1, false
            );

            LocalDate time2 = LocalDate.now();
            Transacao t2 = service.atualizarTransacao(
                    99, "salario", "100.99", "Receita", time2, true
            );
        });
    }

    @Test
    public void naoEditaComValorInvalido()
    {
        Assertions.assertDoesNotThrow(() -> {
            Transacao t1 = service.adicionarTransacao(
                    "compra", "10.00", "Despesa", LocalDate.now(), false
            );

            Assertions.assertThrows(EntradaInvalidaException.class, () -> {
                Transacao t2 = service.atualizarTransacao(
                        t1.getId(), "compra", "", "Despesa", LocalDate.now(), false
                );
            });

            Assertions.assertThrows(EntradaInvalidaException.class, () -> {
                Transacao t2 = service.atualizarTransacao(
                        t1.getId(), "compra", "-10.5", "Despesa", LocalDate.now(), false
                );
            });

            Assertions.assertThrows(EntradaInvalidaException.class, () -> {
                Transacao t2 = service.atualizarTransacao(
                        t1.getId(), "compra", "abc", "Despesa", LocalDate.now(), false
                );
            });
        });
    }

    @Test
    public void naoEditaComTipoInvalido()
    {
        Assertions.assertDoesNotThrow(() -> {
            Transacao t1 = service.adicionarTransacao(
                    "compra", "10.00", "Despesa", LocalDate.now(), false
            );

            Assertions.assertThrows(EntradaInvalidaException.class, () -> {
                Transacao t2 = service.atualizarTransacao(
                        t1.getId(), "compra", "10.5", "", LocalDate.now(), false
                );
            });

            Assertions.assertThrows(EntradaInvalidaException.class, () -> {
                Transacao t2 = service.atualizarTransacao(
                        t1.getId(), "compra", "10.5", "despesa", LocalDate.now(), false
                );
            });
        });
    }

    @Test
    public void listaTransacoes()
    {
        Assertions.assertDoesNotThrow(() -> {
            Transacao t1 = service.adicionarTransacao(
                    "compra", "8.5", "Despesa", LocalDate.now(), false
            );
            Transacao t2 = service.adicionarTransacao(
                    "compra", "8.5", "Despesa", LocalDate.now(), false
            );

            Assertions.assertEquals(2, service.listarTransacoes().size());
        });
    }

    @Test
    public void removeTransacoes()
    {
        Assertions.assertDoesNotThrow(() -> {
            Transacao t1 = service.adicionarTransacao(
                    "compra", "8.5", "Despesa", LocalDate.now(), false
            );

            service.removerTransacao(service.listarTransacoes(), t1);

            Assertions.assertEquals(0, service.listarTransacoes().size());
        });
    }
}
