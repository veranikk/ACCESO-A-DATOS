package acceso_a_datos;

import java.io.*;
import java.util.*;

	class Persona implements Serializable {
		String nombre;
		int edad;
	
		Persona(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
		}
	}

public class PruebaObjectInputOutput {

	public static void main(String[] args) throws IOException,
		ClassNotFoundException {
		List<Persona> lista = Arrays.asList(
		new Persona("Ana", 20),
		new Persona("Luis", 22)
	);

	ObjectOutputStream oos = new ObjectOutputStream(new
	FileOutputStream("personas.dat"));
	oos.writeObject(lista);
	oos.close();

	ObjectInputStream ois = new ObjectInputStream(new
	FileInputStream("personas.dat"));
	List<Persona> recuperadas = (List<Persona>) ois.readObject();
	ois.close();

		for (Persona p : recuperadas) {
		System.out.println(p.nombre + " tiene " + p.edad + " años");
		}
	}
	
}
