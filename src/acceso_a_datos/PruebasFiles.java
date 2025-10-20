package acceso_a_datos;

import java.io.*;

public class PruebasFiles {

public static void main(String[] args) {
		
		File archivo = new File("C:\\Users\\Tarde\\Downloads\\pruebasAccesoAdatos.txt");

		if (archivo.exists()) {
		System.out.println("Existe el archivo");
		System.out.println("Es fichero: " + archivo.isFile());
		System.out.println("Tamaño: " + archivo.length() + " bytes");
		} else {
		System.out.println("No existe");
		}
	}
}
