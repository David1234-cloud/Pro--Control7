package Programacion;
import java.util.Scanner;
public class Control7_8 {
	

			public static void main(String[] args) {
				// TODO Auto-generated method stub
				
				Scanner entrada = new Scanner(System.in);
				
				System.out.println("Ingrese la calificcacion del estudiante (0 -100)");
				int calificacion =entrada.nextInt();
				
				if (calificacion >=70) {
				System.out.println("Estado: Aprobado");
				} else {
					System.out.println("Estado: Reprobado");
				}
			
				entrada.close();

			}

		}
