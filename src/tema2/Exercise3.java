package tema2;

import java.util.Scanner;

public class Exercise3 {

    public static void main(String[] args) {
    
        // Variable to store the hour
        int hour;
        // Variable to store the minutes
        int minutes;
        
        // Start scanner
        Scanner scanner = new Scanner(System.in);
        
        // Ask the user to enter the mirrored time
        System.out.print("Mirrored time (HH MM): ");
        hour = scanner.nextInt();
        minutes = scanner.nextInt();

        // Calculate the real time
        hour = 11 - hour;
        minutes = 60 - minutes;

        // If minutes equal 60, set minutes to 0, otherwise subtract 1 from the hour
        if (minutes == 60) {  
            minutes = 0;
        } else {
            hour -= 1;
        }
        
        // If hour is less than or equal to 0, set hour to 12
        if (hour <= 0) hour += 12;
        
        // Print the real time
        System.out.printf("Real time: " + hour + ":" + minutes);
        
        // Close scanner
        scanner.close();
    }
}
