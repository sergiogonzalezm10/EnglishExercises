package tema2;

import java.util.Scanner;

public class Exercise5 {

    public static void main(String[] args) {
        
        // String variable for first type
        String type1;
        // String variable for second type
        String type2;
        // Variable to store the first value
        double val1;
        // Variable to store the second value
        double val2;
        // Variable to store the result
        double result = 0;

        // Start scanner
        Scanner scanner = new Scanner(System.in);
        
        // Ask the user to enter a data type
        System.out.print("Enter a data type (V, D or T): ");
        type1 = scanner.nextLine().toUpperCase();

        // Switch to handle input values for V, D or T
        switch (type1) {
            case "V", "D", "T":
                System.out.print("Enter the value for this data type: ");
                val1 = scanner.nextDouble();
                scanner.nextLine(); // Consume leftover newline

                System.out.print("Enter another data type (V, D or T): ");
                type2 = scanner.nextLine().toUpperCase();
                
                // Switch to handle the second data type
                switch (type2) {
                    case "V", "D", "T":
                        if (!type1.equals(type2)) {
                            System.out.print("Enter the value for this data type: ");
                            val2 = scanner.nextDouble();

                            switch (type1 + type2) {
                                case "VT", "TV":
                                    result = val1 * val2;
                                    System.out.println("RESULT: D = " + result);
                                    break;
                                case "DV", "VD":
                                    if (type1.equals("D")) {
                                        result = val1 / val2;
                                    } else {
                                        result = val2 / val1;
                                    }
                                    System.out.println("RESULT: T = " + result);
                                    break;
                                case "DT", "TD":
                                    if (type1.equals("D")) {
                                        result = val1 / val2;
                                    } else {
                                        result = val2 / val1;
                                    }
                                    System.out.println("RESULT: V = " + result);
                                    break;
                            }
                        } else {
                            System.out.println("Error: cannot calculate with two data of the same type.");
                        }
                        break;
                    default:
                        System.out.println("Error: must be V, D or T.");
                }
                break;
            default:
                System.out.println("Error: must be V, D or T.");
        }
        
        // Close scanner
        scanner.close();
    }
}

