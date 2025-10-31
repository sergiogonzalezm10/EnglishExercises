package tema2;

import java.util.Scanner;

public class Exercise1 {

    public static void main(String[] args) {
        
        // Variable to store the total value
        double total = 375.99;
        // Variable to store the chosen screen
        int screen;
        // Variable to store the chosen extra
        int extra;
        
        // Start scanner
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("The basic system costs €375.99");
        System.out.println("1. 38 cm Screen (€75.99)");
        System.out.println("2. 43 cm Screen (€99.99)");
        System.out.print("Choose a screen: ");
        screen = scanner.nextInt();

        // Switch to apply the price depending on the chosen screen
        switch (screen) {
            case 1 -> total += 75.99;
            case 2 -> total += 99.99;
        }

        System.out.println("Do you want an extra?");
        System.out.println("1. Mouse (€25)");
        System.out.println("2. Keyboard (€45)");
        System.out.println("3. Printer (€120)");
        System.out.println("4. None");
        extra = scanner.nextInt();

        // Switch to add the price of the chosen extra to the total
        switch (extra) {
            case 1 -> total += 25;
            case 2 -> total += 45;
            case 3 -> total += 120;
        }

        System.out.println("Total to pay: €" + total);
        
        // Close scanner
        scanner.close();
    }
}

