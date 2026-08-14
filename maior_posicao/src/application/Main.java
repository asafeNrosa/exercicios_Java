package application;

import java.util.Locale;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Quantos números serão adicionados?");
		int n = sc.nextInt();
		double[] numeros = new double[n];
		
		for(int i=0; i<n; i++) {
			System.out.println("Digite um número: ");
			numeros[i]= sc.nextDouble();
		}
		double maiorValor = numeros[0];
		int posicao = 0;
		
		for(int i=1; i<n; i++) {
			if(numeros[i]>maiorValor) {
				maiorValor=numeros[i];
				posicao = i;
			}
		}
		
		
		System.out.println("O maior valor é "+ maiorValor);
		System.out.println("A sua posição é "+ posicao + " no array.");
		
		
		
		sc.close();
		
		
	}

}
