package acceso_a_datos_excepciones;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class EjercicioExcepciones1 {
	
	public static void main(String [] args) throws IOException {
		
		int[] resultados= new int [5];
		int indice= 0;
		BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Tarde\\VERA\\ACCESO A DATOS\\excepciones\\excepciones.txt"));
		String linea;
		
			while ((linea = br.readLine()) != null) {
				try {
					
				}catch (ArithmeticException e){
					
				}
			}
		br.close();
		
	}
	
}

/**
 * package acceso_a_datos_excepciones;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class EjercicioExcepciones1 {

    public static void main(String[] args) throws IOException {

        int[] resultados = new int[5];  // array fijo de tamaño 5
        int indice = 0;

        // Lectura del fichero (IOException se propaga con throws)
        BufferedReader br = new BufferedReader(
                new FileReader("C:\\Users\\Tarde\\VERA\\ACCESO A DATOS\\excepciones\\excepciones.txt"));
        String linea;

        while ((linea = br.readLine()) != null) {
            try {
                // Limpiar espacios y separar por "/"
                linea = linea.trim();
                String[] partes = linea.split("/");

                int num1 = Integer.parseInt(partes[0].trim());
                int num2 = Integer.parseInt(partes[1].trim());

                // Puede lanzar ArithmeticException
                int division = num1 / num2;

                // Puede lanzar ArrayIndexOutOfBoundsException
                resultados[indice] = division;
                indice++;

            } catch (ArithmeticException e) {
                System.out.println("⚠️ Error: división por cero → " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("⚠️ Error: demasiadas operaciones en el fichero → " + e.getMessage());
                break; // salimos del bucle porque el array está lleno
            } catch (Exception e) {
                System.out.println("⚠️ Error inesperado procesando línea: " + linea + " → " + e.getMessage());
            }
        }

        br.close(); // cerramos el BufferedReader

        System.out.println("\n--- Resultados ---");
        for (int i = 0; i < resultados.length; i++) {
            try {
                System.out.println("Resultado " + (i + 1) + ": " + resultados[i]);
                String resultadoStr = String.valueOf(resultados[i]);

                // Intentamos acceder a la segunda cifra
                char segundaCifra = resultadoStr.charAt(1);
                System.out.println("Segunda cifra: " + segundaCifra);

            } catch (StringIndexOutOfBoundsException e) {
                System.out.println("⚠️ Error: el resultado no tiene segunda cifra.");
            } catch (Exception e) {
                System.out.println("⚠️ Error inesperado mostrando resultado: " + e.getMessage());
            }
        }

        System.out.println("\nPrograma finalizado correctamente.");
    }
}

 */
