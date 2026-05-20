package Programacion;

import java.util.Scanner;

public class Control7_10 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("-----Tablas de multiplicar del 1 al 10-----");
		for (int a = 1; a <= 10; a++) {
			System.out.println("Tabla del: "+ a);
		
		for (int b = 1; b <= 10; b++) {
			System.out.println(a + " x " + b +" = " + (a*b));
		}
		}
	
	}

}
