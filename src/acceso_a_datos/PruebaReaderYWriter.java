package acceso_a_datos;

import java.io.*;

public class PruebaReaderYWriter {

	public static void main(String[] args)throws IOException{
		FileWriter fileW = new FileWriter("C:\\Users\\Tarde\\Downloads\\pruebasAccesoAdatos.txt");
		fileW.write("Holii");
		fileW.close();

		FileReader fileR = new FileReader("C:\\Users\\Tarde\\Downloads\\pruebasAccesoAdatos.txt");
		int c;
		while ((c = fileR.read()) != -1) {
		System.out.print((char) c);
		}
		fileR.close();
		}
	
}
