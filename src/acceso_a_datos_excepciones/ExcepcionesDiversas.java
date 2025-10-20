package acceso_a_datos_excepciones;

public class ExcepcionesDiversas {

	public static void main(String[]arg) {
		
		int nums[][]= new int [2][3];
		for (int i =0; i<2;i++) {
			for(int j=0; j<3; j++) {
				nums[i][j]= i+j;
			}
		}
		
		for (int i=0; i<3; i++) {
			for(int j=0; j<3; j++) {
				try {
					System.out.println("Segunda cifra de 5 numeros sumados["+i+"]["+j+"]/"+j+"= ");
					System.out.println(String.valueOf(5 * nums[i][j]/j).charAt(1));
				}catch(ArithmeticException e){
					System.out.println("Error: aritmetico 5* "+nums[i][j]+"/"+j);
				}catch(ArrayIndexOutOfBoundsException e) {
					System.out.println("Error: No existe nums["+i+"]["+j+"]");
				}catch(Exception e) {
					System.out.println("Error: de otro tipo al calcular segunda cifra de 5*"+nums[i][j]+"/"+j);
					System.out.println();
					e.printStackTrace();
				}
				
			}
		}
	}
}
