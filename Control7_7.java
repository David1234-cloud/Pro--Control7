package Programacion;
import java.util.Scanner;
public class Control7_7 {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			Scanner entrada = new Scanner(System.in);
			
			System.out.println("Ingrese el numero A:");
			int numeroA =entrada.nextInt();
			
			System.out.println("Ingrese el numero B:");
			int numeroB =entrada.nextInt();
			
			int resultado=numeroA * numeroB;
			
			System.out.println("el resultado de sumar A + B " + resultado);
			entrada.close();

		}

	}
