package Programacion;
import java.util.Scanner;
public class Control7_2 {



		public static void main(String[] args) {
			// TODO Auto-generated method stub
			contar(5);
	    }

	    public static void contar(int n) {
	        if (n < 1) return; // Caso base
	        System.out.println(n);
	        contar(n - 1);

		}

	}