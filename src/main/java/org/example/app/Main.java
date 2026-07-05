package org.example.app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean running = true;
        int input;
        Scanner scan = new Scanner(System.in);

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

            switch (input) {
                case 1:
                    // TODO: create
                    break;
                case 2:
                    // TODO: list
                    break;
                case 3:
                    // TODO: saldo
                    break;
                case 4:
                    // TODO: remove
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
