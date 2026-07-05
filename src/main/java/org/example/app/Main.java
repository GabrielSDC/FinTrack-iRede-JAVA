package org.example.app;

import org.example.controller.FinTracker;
import org.example.model.Transacao;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int input;
        boolean running = true;
        Scanner scan = new Scanner(System.in);
        FinTracker controller = new FinTracker();

        while (running) {
            System.out.print("""
                    ===== FINTRACK - SEU CONTROLE FINANCEIRO =====
                    1. Adicionar nova transação
                    2. Listar transações
                    3. Mostrar saldo atual
                    4. Remover transação
                    5. Sair
                    """);

            input = scan.nextInt();
            scan.nextLine();

            switch (input) {
                case 1:
                    System.out.print("Descrição: ");
                    String descricao = scan.nextLine();

                    System.out.print("Valor: ");
                    double valor = scan.nextDouble();

                    System.out.print("É receita? (true ou false): ");
                    boolean receita = scan.nextBoolean();

                    scan.nextLine();

                    System.out.print("Data: ");
                    LocalDate data = LocalDate.parse(scan.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                    controller.addTransacion(new Transacao(descricao, valor, receita, data));

                    break;
                case 2:
                    controller.listTransactions();
                    break;
                case 3:
                    controller.showBalance();
                    break;
                case 4:
                    System.out.println("Indice da transação a ser removida: ");

                    int index = scan.nextInt();

                    controller.removeTransaction(index);

                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Entrada Inválida; Escolha uma opção de 1 a 5");
            }
        }
    }
}
