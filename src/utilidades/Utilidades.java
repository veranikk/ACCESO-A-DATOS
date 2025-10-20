package utilidades;

import java.util.Scanner;

public class Utilidades {
	
	
	
	/**devuelve un numero aleatorio pasandole al método un numero mínimo y máximo
	 * @param minimo
	 * @param maximo
	 * @return
	 */
	public static int numeroAleatorio(int minimo,int maximo) {
		return (int)(Math.random()* (maximo-minimo+1))+minimo;
	}
	
	/**devuelve un numero aleatorio LONG
	 * 
	 * @param minimo
	 * @param maximo
	 * @return
	 */
	public static long numAlLong (long minimo, long maximo) {
		return (long)(Math.random()*(maximo-minimo+1))+minimo;
		//hay que poner en los parametros una L minúscula
	}
	
	
	/** devuelve un numero decimal aleatorio entre 
	 * 
	 * @param minimo
	 * @param maximo
	 * @return
	 */
	public static double doubleAleatorio(int minimo, int maximo) {
		return (Math.random()* (maximo-minimo+1))+minimo;
	}
	
	
	/**
	 * 
	 * @return
	 */
	public static String nombresMYHAleatorio(){
		String[] nombres_hombres = {"Hugo","Martín","Lucas","Mateo","Leo","Daniel","Alejandro","Pablo",
				"Manuel","Álvaro","Adrián","David","Mario","Enzo","Diego","Marcos","Izan","Javier", 
				"Marco","Álex","Bruno","Oliver","Miguel","Thiago","Antonio","Marc","Carlos","Ángel", 
				"Juan","Gonzalo","Gael","Sergio","Nicolás","Dylan","Gabriel","Jorge","José","Adam", 
				"Liam","Eric","Samuel","Darío","Héctor","Luca","Iker","Amir","Rodrigo","Saúl","Víctor", 
				"Francisco","Iván","Jesús","Jaime","Aarón","Rubén","Ian","Guillermo","Erik","Mohamed", 
				"Julen","Luis","Pau","Unai","Rafael","Joel","Alberto","Pedro","Raúl","Aitor","Santiago", 
				"Rayan","Pol","Nil","Noah","Jan","Asier","Fernando","Alonso","Matías","Biel","Andrés", 
				"Axel","Ismael","Martí","Arnau","Imran","Luka","Ignacio","Aleix","Alan","Elías","Omar", 
				"Isaac","Youssef","Jon","Teo","Mauro","Óscar","Cristian","Leonardo","Lucía","Sofía",
				"Martina","María","Julia","Paula","Valeria","Emma",
				"Daniela","Carla","Alba","Noa","Alma","Sara","Carmen","Vega","Lara","Mia","Valentina",
				"Olivia","Claudia","Jimena","Lola","Chlóe","Aitana","Abril","Ana","Laia","Triana", 
				"Candela","Alejandra","Elena","Vera","Manuela","Adriana","Inés","Marta","Carlota","Irene", 
				"Victoria","Blanca","Marina","Laura","Rocío","Alicia","Clara","Nora","Lía","Ariadna",
				"Zoe","Amira","Gala","Celia","Leire","Eva","Ángela","Andrea","África","Luna","Ainhoa", 
				"Ainara","India","Nerea","Ona","Elsa","Isabel","Leyre","Gabriela","Aina","Cayetana", 
				"Iria","Jana","Mar","Cloe","Lina","Julieta","Adara","Naia","Iris","Nour","Mara","Helena", 
				"Yasmín","Natalia","Arlet","Diana","Aroa","Amaia","Cristina","Nahia","Isabella","Malak", 
				"Elia","Carolina","Berta","Fátima","Nuria","Azahara","Macarena","Aurora"};
		return nombres_hombres[(int)numeroAleatorio(0,nombres_hombres.length -1)];
	}
	
	/**
	 * 
	 * @return
	 */
	public static String nombreHombreAleatorio(){
		String[] nombres_hombres = {"Hugo","Martín","Lucas","Mateo","Leo","Daniel","Alejandro","Pablo",
				"Manuel","Álvaro","Adrián","David","Mario","Enzo","Diego","Marcos","Izan","Javier", 
				"Marco","Álex","Bruno","Oliver","Miguel","Thiago","Antonio","Marc","Carlos","Ángel", 
				"Juan","Gonzalo","Gael","Sergio","Nicolás","Dylan","Gabriel","Jorge","José","Adam", 
				"Liam","Eric","Samuel","Darío","Héctor","Luca","Iker","Amir","Rodrigo","Saúl","Víctor", 
				"Francisco","Iván","Jesús","Jaime","Aarón","Rubén","Ian","Guillermo","Erik","Mohamed", 
				"Julen","Luis","Pau","Unai","Rafael","Joel","Alberto","Pedro","Raúl","Aitor","Santiago", 
				"Rayan","Pol","Nil","Noah","Jan","Asier","Fernando","Alonso","Matías","Biel","Andrés", 
				"Axel","Ismael","Martí","Arnau","Imran","Luka","Ignacio","Aleix","Alan","Elías","Omar", 
				"Isaac","Youssef","Jon","Teo","Mauro","Óscar","Cristian","Leonardo"};
		return nombres_hombres[(int)numeroAleatorio(0,nombres_hombres.length -1)];
	}
	
	/**
	 * 
	 * @return
	 */
	public static String nombreMujerAleatorio(){
		String[] nombres_mujer = {"Lucía","Sofía","Martina","María","Julia","Paula","Valeria","Emma",
				"Daniela","Carla","Alba","Noa","Alma","Sara","Carmen","Vega","Lara","Mia","Valentina",
				"Olivia","Claudia","Jimena","Lola","Chlóe","Aitana","Abril","Ana","Laia","Triana", 
				"Candela","Alejandra","Elena","Vera","Manuela","Adriana","Inés","Marta","Carlota","Irene", 
				"Victoria","Blanca","Marina","Laura","Rocío","Alicia","Clara","Nora","Lía","Ariadna",
				"Zoe","Amira","Gala","Celia","Leire","Eva","Ángela","Andrea","África","Luna","Ainhoa", 
				"Ainara","India","Nerea","Ona","Elsa","Isabel","Leyre","Gabriela","Aina","Cayetana", 
				"Iria","Jana","Mar","Cloe","Lina","Julieta","Adara","Naia","Iris","Nour","Mara","Helena", 
				"Yasmín","Natalia","Arlet","Diana","Aroa","Amaia","Cristina","Nahia","Isabella","Malak", 
				"Elia","Carolina","Berta","Fátima","Nuria","Azahara","Macarena","Aurora"};
		return nombres_mujer[(int)numeroAleatorio(0,nombres_mujer.length -1)];
	}
	
	
	/**
	 * 
	 * @return
	 */
	public static String apellidosAleatorio(){
		String[] apellidos = {"García","Rodríguez","González","Fernández","López","Martínez","Sánchez",
				"Pérez","Gómez","Martín","Jimenez","Hernández","Ruiz","Díaz","Moreno","Muñoz","Álvarez",
				"Romero","Gutiérrez","Alonso","Navarro","Torres","Domínguez","Ramos","Vázquez","Ramírez",
				"Gil","Serrano","Morales","Molina","Blanco","Suárez","Castro","Ortega","Delgado","Ortiz",
				"Marin","Rubio","Nuñez","Medina","Sanz","Castillo","Iglesias","Cortés","Garrido","Santos",
				"Guerrero","Lozano","Cano","Cruz","Méndez","Flores","Prieto","Herrera","Peña","León",
				"Márquez","Cabrera","Gallego","Calvo","Vidal","Campos","Reyes","Vega","Fuentes","Carrasco",
				"Diez","Aguilar","Caballero","Nieto","Santana","Vargas","Pascual","Giménez","Herrero",
				"Hidalgo","Montero","Lorenzo","Santiago","Benitez","Duran","Ibáñez","Arias","Mora","Ferrer",
				"Carmona","Vicente","Rojas","Soto","Crespo","Roman","Pastor","Velasco","Parra","Sáez",
				"Moya","Bravo","Rivera","Gallardo","Ares","Soler"};
		return apellidos [(int)numeroAleatorio(0,apellidos.length -1)];
	}
	
	
	/**
	 * 
	 * @return
	 */
	public static char letras(){
		char[] letras = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','Ñ','O','P','Q','R','S','T',
				'U','V','W','X','Y','Z'};
		return letras [(int)numeroAleatorio(0,letras.length -1)];
	}
	
	
	
	/**
	 * 
	 * @param sc
	 * @param mensaje
	 * @return
	 */
	public static String pedirTexto (Scanner sc, String mensaje) {
		System.out.println(mensaje);
		return sc.nextLine();
	}
	
	/**
	 * 
	 * @param sc
	 * @param mensaje
	 * @return
	 */
	public static int pedirNumEnt (Scanner sc, String mensaje) {
		System.out.println(mensaje);
		return sc.nextInt();
	}
	
	/**
	 * 
	 * @param sc
	 * @param mensaje
	 * @return
	 */
	public static double pedirNumDec (Scanner sc, String mensaje) {
		System.out.println(mensaje);
		return sc.nextDouble();
	}
	
	
	public static  String generarDNI() {
		char letras[]={'T','R','W','A','G','M','Y','F','P','D','X','B','N','J','Z','S','Q','V','H','L','C','K','E'};
		int numAl=Utilidades.numeroAleatorio(10000000,99999999);
		int resto=numAl%23;
		char let= letras[resto];
		return String.valueOf(numAl) + let;  
	}
	
	public static String generarCorreo(String nombre) {
		int num= Utilidades.numeroAleatorio(1, 100);
		String correo = num+"@gmail.com";
		correo=nombre+correo;
		return correo;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
