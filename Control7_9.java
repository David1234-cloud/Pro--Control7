package Programacion;

import java.util.Scanner;

public class Control7_9 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Desde (Limite inferior):");
		int d =entrada.nextInt();
		
		System.out.println("Desde (Limite superior):");
		int h =entrada.nextInt();
		
		int suma = 0;
		
		for (int x = d; x <= h; x++) {
			suma+=x;
		}
		
		System.out.println("Suma acumulada por ciclo FOR = " + suma);
		entrada.close();

	}

}
