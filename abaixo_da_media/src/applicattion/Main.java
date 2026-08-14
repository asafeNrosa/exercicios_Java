package applicattion;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Defina o tamanho do seu vetor: ");
		int n = sc.nextInt();
		
		double numeros[] = new double[n];
		System.out.println("Insira os valores: ");
		for(int i=0; i<numeros.length; i++) {
			numeros[i] = sc.nextDouble();
		}
		
		double soma=0;
		double media=0;
		
		for(int i=0; i<numeros.length; i++) {
			soma+= numeros[i];
		}
		
		media = soma/n;
		
		System.out.printf("A média do array é: %.3f%n ", media);
		
		for(int i=0; i<numeros.length; i++) {
			if(numeros[i] <media) {
				System.out.printf("Abaixo da média: %.1f%n", numeros[i]);
			}
		}
		
		sc.close();

	}

}
