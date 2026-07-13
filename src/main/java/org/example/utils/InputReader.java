package org.example.utils;

import org.example.exception.EntradaInvalidaException;
import org.example.model.Transacao;
import org.example.model.TransacaoMensal;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class InputReader {
    public static int scanMainMenu(Scanner scan) throws EntradaInvalidaException {
        int index;

        try {
            System.out.print("""
                    ===== FINTRACK - SEU CONTROLE FINANCEIRO =====
                    1. Adicionar nova transação
                    2. Listar transações
                    3. Mostrar saldo atual
                    4. Remover transação
                    5. Sair
                    """);

            index = scan.nextInt();
            scan.nextLine();

            return index;
        }
        catch (InputMismatchException e) {
            throw new EntradaInvalidaException("Entrada Inválida! Escolha uma opção de 1 a 5");
        }
    }

    public static Transacao scanTransaction(Scanner scan) throws EntradaInvalidaException {
        System.out.print("Descrição: ");
        String descricao = scan.nextLine();

        double valor;

        try {
            System.out.print("Valor: ");
            valor = scan.nextDouble();
        }
        catch (InputMismatchException e) {
            throw new EntradaInvalidaException("Valor inválido!");
        }

        scan.nextLine();

        System.out.print("Receita ou despesa? (r ou d): ");
        String opcao = scan.next();

        if (!opcao.equals("r") && !opcao.equals("d")) {
            throw new EntradaInvalidaException("Entrada Inválida! Digite apenas r p/ receita ou d p/ despesa");
        }

        boolean receita = opcao.equals("r");

        scan.nextLine();

        System.out.print("Transação recorrente? (s ou n): ");
        opcao = scan.next();

        if (!opcao.equals("s") && !opcao.equals("n")) {
            throw new EntradaInvalidaException("Entrada Inválida! Digite apenas s p/ sim ou n p/ não");
        }

        if (opcao.equals("s")) {
            return new TransacaoMensal(descricao, valor, receita, LocalDate.now().getMonthValue());
        }

        return new Transacao(descricao, valor, receita);
    }

    public static int scanRemove(Scanner scan) throws EntradaInvalidaException {
        try {
            System.out.println("Indice da transação a ser removida: ");
            return scan.nextInt();
        }
        catch (InputMismatchException e) {
            throw new EntradaInvalidaException();
        }
    }
}
