package org.example.app;

import org.example.controller.FinTracker;
import org.example.exception.EntradaInvalidaException;
import org.example.utils.InputReader;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean running = true;
        Scanner scan = new Scanner(System.in);
        FinTracker finTrackerController = new FinTracker();

        while (running) {
            try {
                switch (InputReader.scanMainMenu(scan)) {
                    case 1:
                        finTrackerController.addTransaction(InputReader.scanTransaction(scan));
                        break;
                    case 2:
                        finTrackerController.listTransactions();
                        break;
                    case 3:
                        finTrackerController.showBalance();
                        break;
                    case 4:
                        finTrackerController.removeTransaction(InputReader.scanRemove(scan));
                        break;
                    case 5:
                        running = false;
                        break;
                    default:
                        System.out.println("Entrada Inválida! Escolha uma opção de 1 a 5");
                }
            } catch (EntradaInvalidaException e) {
                System.out.println(e.getMessage() + "\n");
                scan.nextLine();
            }
        }
    }
}
