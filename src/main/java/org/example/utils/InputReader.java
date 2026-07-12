package org.example.utils;

import org.example.exception.EntradaInvalidaException;
import org.example.model.Transacao;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
            scan.nextLine();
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
            scan.nextLine();
            throw new EntradaInvalidaException("Valor inválido!");
        }

        scan.nextLine();

        System.out.print("Receita ou despesa? (r ou d): ");
        String opcao = scan.next();

        if (!opcao.equals("r") && !opcao.equals("d")) {
            scan.nextLine();
            throw new EntradaInvalidaException("Entrada Inválida! Digite apenas r p/ receita ou d p/ despesa");
        }

        boolean receita = opcao.equals("r");

        scan.nextLine();

        LocalDate data;

        try {
            System.out.print("Data (dd/mm/aaaa): ");
            data = LocalDate.parse(
                    scan.nextLine(),
                    DateTimeFormatter.ofPattern("dd/MM/yyyy")
            );
        }
        catch (Exception e) {
            throw new EntradaInvalidaException("Data Inválida! Ela deve ter o formato dd/mm/aaaa");
        }

        return new Transacao(descricao, valor, receita, data);
    }

    public static int scanRemove(Scanner scan) throws EntradaInvalidaException {
        int index;

        try {
            System.out.println("Indice da transação a ser removida: ");
            return scan.nextInt();
        }
        catch (InputMismatchException e) {
            scan.nextLine();
            throw new EntradaInvalidaException();
        }
    }
}
