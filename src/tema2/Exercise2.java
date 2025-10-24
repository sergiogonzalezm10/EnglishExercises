package tema2;

import java.util.Scanner;

public class Exercise2 {

	public static void main(String[] args) {
	
			//Variable para almacenar el dinero
	        double dinero;
	        //Variable para almacenar las tasas
	        double tasa = 0;
	        //Variable para almacenar el interés
	        double interes;
	        //Variable tipo String para almacenar el tipo de cuenta escogida
	        String tipo;
	        
	        //Inicio escáner
	        Scanner sc = new Scanner(System.in);
	        
	        //Imprimimos que indiquemos la cantidad 
	        System.out.print("Cantidad (€): ");
	        dinero = sc.nextDouble();
	        //Imprimimos que indiquemos el tipo de cuenta
	        System.out.print("Tipo de cuenta (A, B, C, X): ");
	        tipo = sc.next();

	        //Switch para dependiendo el caso escogido se aplican unas tasas
	        switch (tipo) {
	            case "A","a" -> tasa = 0.015;
	            case "B","b" -> tasa = 0.02;
	            case "C","c" -> tasa = 0.015;
	            case "X","x" -> tasa = 0.05;
	        }
	        
	        //Operación para calcular el interés
	        interes = dinero * tasa;
	        System.out.println("Interés ganado: " + interes + " €");
	        //Cierre escáner
	        sc.close();
	    }

	}


