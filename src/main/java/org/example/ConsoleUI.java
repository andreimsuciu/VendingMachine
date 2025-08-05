package org.example;

import org.example.errorhandling.InvalidOperationException;

import java.util.Map;
import java.util.Scanner;

public class ConsoleUI {
    VendingMachine vendingMachine;

    public void run() {
        boolean running = true;
        Scanner scanner = new Scanner(System.in);
        vendingMachine = new VendingMachineImpl(restock(5, 6, 10), new CoinHandler());
        printMenu();
        while (running) {
            System.out.println("Input command: ");
            String input = scanner.nextLine();
            String[] command = input.split(" ");
            try {
                switch (command[0]) {
                    case "1" -> printMenu();
                    case "2" -> System.out.println("Current credit: " +
                            vendingMachine.insertCoin(command[1]));
                    case "3" -> System.out.println("You selected: " +
                            vendingMachine.selectProduct(command[1]).toStringSelect());
                    case "4" -> System.out.println("Thank you for your purchase.\nHere is your change: " +
                            vendingMachine.buyProduct());
                    case "5" -> System.out.println("Canceled transaction.\nHere is your change: " +
                            vendingMachine.cancelTransaction());
                    case "6" -> {
                        vendingMachine.resetMachine(
                                restock(Integer.parseInt(command[1]),
                                        Integer.parseInt(command[2]),
                                        Integer.parseInt(command[3])
                                ));
                        System.out.println(vendingMachine.getStock());
                    }

                    case "7" -> running = false;

                    default -> System.out.println("Unrecognized command");
                }
            } catch (InvalidOperationException ex) {
                System.out.println(ex.getMessage() + " Error code:" + ex.getErrorId());
            }

        }
    }

    private void printMenu() {
        String menu = "== VENDING MACHINE ==\n" +
                "Stock:\n" +
                vendingMachine.getStock() + "\n\n" +
                "1. Print Menu\n" +
                "2. Insert Coin: 2 [coin]\n" +
                "3. Select Product: 3 [product code]\n" +
                "4. Buy Product: 4\n" +
                "5. Cancel Transaction: 5\n" +
                "6. Restock: 6 [Coke quantity][Pepsi quantity][Water quantity]\n" +
                "7. Exit: 7";

        System.out.println(menu);
    }

    private Map<String, Product> restock(int cokeQty, int pepsiQty, int waterQty) {
        return Map.of(
                "1", new Product("Coke", 150, cokeQty),
                "2", new Product("Pepsi", 145, pepsiQty),
                "3", new Product("Water", 90, waterQty)
        );

    }
}
