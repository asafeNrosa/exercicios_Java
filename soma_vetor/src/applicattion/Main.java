package applicattion;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Quantos valores serão adicionados?");
		int n = sc.nextInt();
		
		double numeros[]= new double[n];
		
		for(int i=0; i<numeros.length; i++) {
			numeros[i] = sc.nextDouble();
		}
		
		for(int i=0; i<numeros.length; i++) {
			System.out.print(numeros[i] +" ");
		}
		
		double soma = 0;
		
		
		for(int i=0; i<numeros.length; i++) {
			soma += numeros[i];
		}
		double media = soma/n;
		
		System.out.println();
		System.out.println("A soma dos valores é " + soma);
		System.out.println("A média dos valores é " + media);
		
		sc.close();

	}

}
