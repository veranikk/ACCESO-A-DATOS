package acceso_a_datos;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class PruebaInputOutput {
	
	public static void main(String[] args) throws IOException {
		FileOutputStream fos = new FileOutputStream("C:\\Users\\Tarde\\Downloads\\tecnologia-de-grabacion-y-microfono-de-podcast-para-"
				+ "transmision-en-vivo-utilizado-para-grabar-debates-de-contenido-para-el-canal-de-internet-transmision-de-produccion-de"
				+ "-sonido-en-la-estacion-transmision-en-linea-c.jpg");
		fos.write(76);
		fos.write(200);
		fos.close();

		FileInputStream fis = new FileInputStream("C:\\Users\\Tarde\\Downloads\\tecnologia-de-grabacion-y-microfono-de-podcast-para-"
				+ "transmision-en-vivo-utilizado-para-grabar-debates-de-contenido-para-el-canal-de-internet-transmision-de-produccion-de"
				+ "-sonido-en-la-estacion-transmision-en-linea-c.jpg");

		int b;
		while ((b = fis.read()) != -1) {
		System.out.println("Byte leído: " + b + " -> " + (char) b);
		}
		fis.close();
		}
}
