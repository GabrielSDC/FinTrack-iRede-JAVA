package org.example.app;

import org.example.controller.FinTracker;
import org.example.exception.EntradaInvalidaException;
import org.example.utils.InputReader;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws EntradaInvalidaException {
        boolean running = true;
        Scanner scan = new Scanner(System.in);
        FinTracker controller = new FinTracker();

        while (running) {
            try {
                switch (InputReader.scanMainMenu(scan)) {
                    case 1:
                        controller.addTransaction(InputReader.scanTransaction(scan));
                        break;
                    case 2:
                        controller.listTransactions();
                        break;
                    case 3:
                        controller.showBalance();
                        break;
                    case 4:
                        controller.removeTransaction(InputReader.scanRemove(scan));
                        break;
                    case 5:
                        running = false;
                        break;
                    default:
                        System.out.println("Entrada Inválida! Escolha uma opção de 1 a 5");
                }

                System.out.println("");
            } catch (EntradaInvalidaException e) {
                System.out.println(e.getMessage() + "\n");
                scan.nextLine();
            }
        }

        scan.close();
    }
}
