package tema2;

import java.util.Scanner;

public class Exercise2 {

    public static void main(String[] args) {
    
        // Variable to store the amount of money
        double money;
        // Variable to store the rate
        double rate = 0;
        // Variable to store the interest
        double interest;
        // String variable to store the chosen account type
        String accountType;
        
        // Start scanner
        Scanner scanner = new Scanner(System.in);
        
        // Ask the user to enter the amount
        System.out.print("Amount (€): ");
        money = scanner.nextDouble();
        // Ask the user to enter the account type
        System.out.print("Account type (A, B, C, X): ");
        accountType = scanner.next();

        // Switch to apply the rate depending on the chosen account type
        switch (accountType) {
            case "A", "a" -> rate = 0.015;
            case "B", "b" -> rate = 0.02;
            case "C", "c" -> rate = 0.015;
            case "X", "x" -> rate = 0.05;
        }
        
        // Calculate the interest
        interest = money * rate;
        System.out.println("Interest earned: €" + interest);
        // Close scanner
        scanner.close();
    }

}


