package Programacion;
import java.util.Scanner;
public class Control7_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Ingrese la base del rectangulo");
		double base=entrada.nextDouble();
		
		System.out.println("Ingrese la altura del rectangulo");
		double altura = entrada.nextDouble();
		
		double area=base * altura;
		
		System.out.println("el area del rectangulo es: " + area);
		entrada.close();

	}

}
