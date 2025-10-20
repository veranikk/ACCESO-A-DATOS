package acceso_a_datos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class PruebaBufferedRYW {
	public static void main(String[] args) throws IOException {

		BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\Tarde\\Downloads\\pruebasAccesoAdatos.txt"));
		//ponemos \n para hacer un salto de línea
		bw.write("Primera línea\nSegunda línea\nHola\nMe duele la cabeza");
		bw.close();

		BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Tarde\\Downloads\\pruebasAccesoAdatos.txt"));
		String linea;
		while ((linea = br.readLine()) != null) {
		System.out.println(linea);
		}
		br.close();
		}
}
