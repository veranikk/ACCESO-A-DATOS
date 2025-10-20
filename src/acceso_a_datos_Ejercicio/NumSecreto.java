package acceso_a_datos_Ejercicio;

import java.io.*;
import java.util.Scanner;

import utilidades.Utilidades;

public class NumSecreto {
	
	private static Scanner sc = new Scanner(System.in);
	static String file= "record.txt";

	public static void main(String[] args){
	
		int record= leerRecord();
		
		System.out.println("Bienvenido al juego del número secreto, escribe un número entre 0 y 100 en el menor número de intentos.");
        boolean seguir = true;
        
        while (seguir) {
            int numSecreto = Utilidades.numeroAleatorio(0, 100);
            System.out.println(numSecreto);
            int intentos = 0;
            int intentoUsuario;

            do {
                System.out.print("Tu intento: ");
                intentoUsuario = sc.nextInt();
                intentos++;

                if (intentoUsuario != numSecreto) {
                    System.out.println("Sigue intentándolo...");
                }else{
                	System.out.println("Correcto. Has adivinado el número en " + intentos + " intentos.");
                    if (intentos < record) {
                        System.out.println("¡Nuevo récord!");
                        guardarRecord(intentos);
                    }
                }
            } while (intentoUsuario != numSecreto);

            System.out.print("¿Quieres jugar otra vez? (si/no): ");
            String respuesta = sc.next().toLowerCase();
            seguir = respuesta.equals("si");
        }

        System.out.println("¡Adiósss!");
        sc.close();
		
	}
	
	public static int leerRecord() {
		try (BufferedReader br = new BufferedReader(new FileReader(file))) {
	        String linea = br.readLine();
	        if (linea != null) {
	            return Integer.parseInt(linea.trim());
	        }
	    } catch (IOException | NumberFormatException e) {
	        System.out.println("Error al leer el récord. Se usará -1 como valor por defecto.");
	    }
	    return -1;
	}
		
	public static void guardarRecord(int intentos) {
		 try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
		        bw.write(String.valueOf(intentos));
		    } catch (IOException e) {
		        System.out.println("Error al guardar el récord.");
		    }

	}
}
