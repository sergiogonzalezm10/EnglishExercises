package tema2;

import java.util.Scanner;

public class Exercise1 {

	public static void main(String[] args) {
		 	
			//Variable para almacenar el valor total 
	        double total = 375.99;
	        //Variable para almacenar la pantalla escogida
	        int pantalla;
	        //Variable para almacenar los extras
	        int extra;
	        
	        //Inicio escáner
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.println("El sistema básico cuesta 375.99 €");
	        System.out.println("1. Pantalla 38 cm (75.99 €)");
	        System.out.println("2. Pantalla 43 cm (99.99 €)");
	        System.out.print("Elija pantalla: ");
	        pantalla = sc.nextInt();

	        //Switch para dependiendo de la pantalla, aplicarme un precio u otro
	        switch (pantalla) {
	            case 1 -> total += 75.99;
	            case 2 -> total += 99.99;
	        }

	        System.out.println("¿Desea un extra?");
	        System.out.println("1. Ratón (25 €)");
	        System.out.println("2. Teclado (45 €)");
	        System.out.println("3. Impresora (120 €)");
	        System.out.println("4. Ninguno");
	        extra = sc.nextInt();

	        //Switch para dependiendo del extra escogido sumarle al total una cantidad de dinero
	        switch (extra) {
	            case 1 -> total += 25;
	            case 2 -> total += 45;
	            case 3 -> total += 120;
	        }

	        System.out.println("Total a pagar: " + total + " €");
	        
	        //Cierre escáner
	        sc.close();
	    }
	}
