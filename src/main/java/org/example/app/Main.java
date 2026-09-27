package org.example.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.example.controller.FinTracker;
import org.example.exception.EntradaInvalidaException;
import org.example.utils.InputReader;

import java.net.URL;
import java.util.Scanner;

public class Main extends Application {
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        URL url = Main.class.getResource("transaction-table-view.fxml");
        FXMLLoader loader = new FXMLLoader(url);
        Scene scene = new Scene(loader.load(), 500, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void originalLoop() {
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
