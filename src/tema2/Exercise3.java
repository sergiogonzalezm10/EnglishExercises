package tema2;

import java.util.Scanner;

public class Exercise3 {

	public static void main(String[] args) {
	
			//Variable para almacenar la hora
	        int h;
	        //Variable para almacenar los minutos
	        int m;
	        
	        //Inicio escáner
	        Scanner sc = new Scanner(System.in);
	        
	        //Imprimimos que indiquemos la hora y los minutos
	        System.out.print("Hora en el espejo (HH MM): ");
	        h = sc.nextInt();
	        m = sc.nextInt();

	        // Calcula la hora real
	        h = 11 - h;
	        m = 60 - m;

	        //Condicional if por si los minutos es igual a 60 , el minuto es 0
	        if (m == 60) {  
	            m = 0;
	        } else { //Sino la hora es menos 1
	            h -= 1;
	        }
	        
	        //Condicional if si la hora es menos que 0, la hora es 12
	        if (h <= 0) h += 12;
	        
	        //Imprimimos la hora real
	        System.out.printf("Hora real: " + h + ":" + m);
	        
	        //Cierre escáner
	        sc.close();
	    }
	}