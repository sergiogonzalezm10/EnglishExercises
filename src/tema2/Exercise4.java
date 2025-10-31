package tema2;

import java.util.Scanner;

public class Exercise4 {

    public static void main(String[] args) {
      
        // Variable to store the amount to pay
        int amountToPay;
        // Variable to store the amount given
        int amountGiven;
        // Variable to store the change
        int change;
        // Variable to store how much is missing
        int missing;
        // Coin variables
        int coin2e = 0;
        int coin1e = 0;
        int coin50c = 0;
        int coin20c = 0;
        int coin10c = 0;
        int coin5c = 0;
        int coin2c = 0;
        int coin1c = 0;
       
        // Start scanner
        Scanner scanner = new Scanner(System.in);
        
        // Ask the user to enter the amount to pay
        System.out.print("Amount to pay (cents): ");
        amountToPay = scanner.nextInt();
        // Ask the user to enter the amount given
        System.out.print("Amount given (cents): ");
        amountGiven = scanner.nextInt();
        
        // Calculate the change
        change = amountGiven - amountToPay;
        missing = amountToPay - amountGiven;
        
        // Determine coins for the change
        if (change >= 200) {
            coin2e = change / 200;
            change = change % 200;
        } else if (change >= 100) {
            coin1e = change / 100;
            change = change % 100;
        } else if (change >= 50) {
            coin50c = change / 50;
            change = change % 50;
        } else if (change >= 20) {
            coin20c = change / 20;
            change = change % 20;
        } else if (change >= 10) {
            coin10c = change / 10;
            change = change % 10;
        } else if (change >= 5) {
            coin5c = change / 5;
            change = change % 5;
        } else if (change >= 2) {
            coin2c = change / 2;
            change = change % 2;
        } else if (change >= 1) {
            coin1c = change;
            change = 0;
        }
        
        // Print messages based on payment
        if (amountToPay > amountGiven) {
            System.out.println("Missing " + missing + " cents");
        } else if (amountToPay == amountGiven) {
            System.out.println("Exact amount given");
        }
        
        // Print the coins
        System.out.println("Coins of 2€, 1€, 50c, 20c, 10c, 5c, 2c, 1c:");
        System.out.println(coin2e + " " + coin1e + " " + coin50c + " " + coin20c + " " 
                           + coin10c + " " + coin5c + " " + coin2c + " " + coin1c);
        
        // Close scanner
        scanner.close();
    }

}

