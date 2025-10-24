package tema2;

import java.util.Scanner;

public class Exercise5 {
	
	public static void main(String[] args) {
			
				//Variable tipo String tipo1
		        String tipo1;
		        //Variable tipo String tipo2
		        String tipo2;
		        //Variable para almacenar el primer valor
		        double val1;
		        //Variable para almacenar el segundo valor
		        double val2;
		        //Variable para almacenar el resultado
		        double resultado = 0;

		        //Inicio escáner
		        Scanner sc = new Scanner(System.in);
		        
		        //Imprimimos que introduzcamos un tipo de dato
		        System.out.print("Introduce un tipo de dato (V, D o T): ");
		        tipo1 = sc.nextLine().toUpperCase();

		        //Switch para introducir los valores del dato u otro tipo de dato, en el caso de que sea V , D , T
		        switch (tipo1) {
		            case "V", "D", "T":
		                System.out.print("Introduce el valor de ese dato: ");
		                val1 = sc.nextDouble();
		                sc.nextLine(); 

		                System.out.print("Introduce otro tipo de dato (V, D o T): ");
		                tipo2 = sc.nextLine().toUpperCase();
		                
		              //Switch para introducir los valores del dato u otro tipo de dato, en el caso de que sea V , D , T
		                switch (tipo2) {
		                    case "V", "D", "T":
		                        if (!tipo1.equals(tipo2)) {
		                            System.out.print("Introduce el valor de ese dato: ");
		                            val2 = sc.nextDouble();

		                            switch (tipo1 + tipo2) {
		                                case "VT", "TV":
		                                    resultado = val1 * val2;
		                                    System.out.println("RESULTADO: D = " + resultado);
		                                    break;
		                                case "DV", "VD":
		                                    if (tipo1.equals("D")) {
		                                        resultado = val1 / val2;
		                                    } else {
		                                        resultado = val2 / val1;
		                                    }
		                                    System.out.println("RESULTADO: T = " + resultado);
		                                    break;
		                                case "DT", "TD":
		                                    if (tipo1.equals("D")) {
		                                        resultado = val1 / val2;
		                                    } else {
		                                        resultado = val2 / val1;
		                                    }
		                                    System.out.println("RESULTADO: V = " + resultado);
		                                    break;
		                            }
		                        } else {
		                            System.out.println("Error: no se puede calcular con dos datos del mismo tipo.");
		                        }
		                        break;
		                    default:
		                        System.out.println("Error: Debe ser V, D o T.");
		                }
		                break;
		            default:
		                System.out.println("Error: Debe ser V, D o T.");
		        }
		        
		        //Cierre escáner
		        sc.close();
		    }
		}

