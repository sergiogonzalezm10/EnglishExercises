package tema2;

import java.util.Scanner;

public class Exercise4 {

	public static void main(String[] args) {
		  
			//Variable para almacenar la cantidad a pagar
	        int pagar;
	        //Variable para almacenar la cantidad a entregar
	        int entregar;
	        //Variable para almacenar la cantidad del cambio
	        int cambio;
	        //Variable para almecenar cuanto dinero falta
	        int falta;
	        //Variables monedas
	        int m2e = 0;
	        int m1e = 0;
	        int m50 = 0;
	        int m20 = 0;
	        int m10 = 0; 
	        int m5 = 0;
	        int m2 = 0;
	        int m1 = 0;
	       
	        //Inicio escáner
	        Scanner sc = new Scanner(System.in);
	        
	        //Imprimimos quen introduzcamos la cantidad a pagar
	        System.out.print("Cantidad a pagar (cts): ");
	        pagar = sc.nextInt();
	        //Imprimimos quen introduzcamos la cantidad a entregar
	        System.out.print("Cantidad entregada (cts): ");
	        entregar = sc.nextInt();
	        
	        //Operación para calcular el cambio
	        cambio = entregar - pagar;
	        
	        falta = pagar - entregar;
	        
	        //Condicional para comparar la cantidad del cambio 
	        if (cambio >= 200) {
	            m2e = cambio / 200;
	            cambio = cambio % 200;
	        }

	        else if (cambio >= 100) {
	            m1e = cambio / 100;
	            cambio = cambio % 100;
	        }

	        else if (cambio >= 50) {
	            m50 = cambio / 50;
	            cambio = cambio % 50;
	        }

	        else if (cambio >= 20) {
	            m20 = cambio / 20;
	            cambio = cambio % 20;
	        }

	        else if (cambio >= 10) {
	            m10 = cambio / 10;
	            cambio = cambio % 10;
	        }

	        else if (cambio >= 5) {
	            m5 = cambio / 5;
	            cambio = cambio % 5;
	        }

	        else if (cambio >= 2) {
	            m2 = cambio / 2;
	            cambio = cambio % 2;
	        }

	        else if (cambio >= 1) {
	            m1 = cambio;
	            cambio = 0;
	        } if (pagar > entregar) {
	        	
	        	System.out.println("Faltan " + falta + " céntimos");
	        } else if (pagar == entregar) {
	        	System.out.println("Es el dinero justo");
	        	
	        }

	        
	        System.out.println("Monedas de 2€, 1€, 50c, 20c, 10c, 5c, 2c, 1c:");
	        System.out.println(m2e + " " + m1e + " " + m50 + " " + m20 + " " + m10 + " " + m5 + " " + m2 + " " + m1);
	        
	   //Cierre escáner
	   sc.close();
	    
	}

}
