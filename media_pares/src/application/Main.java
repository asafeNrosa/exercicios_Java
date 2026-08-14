package application;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Quantos valores terá o array: ");
		int n = sc.nextInt();
		
		double vetorNum[] = new double[n];
		
		System.out.println("Digite os valores: ");
		for(int i=0; i<vetorNum.length; i++) {
			vetorNum[i]=sc.nextDouble();
		}
		
		double soma = 0.0;
		double media = 0.0;
		int casa = 0;
		
		for(int i=0; i<n; i++) {
			if(vetorNum[i]%2 == 0) {
				soma+=vetorNum[i];
				casa++;
				
			}
		}
		
		if(soma<=0) {
			System.out.println("Não foram digitados números pares.");
		}
		else
		{
			media= soma/casa;
			System.out.printf("A média de seus numeros pares é: %.1f%n", media);
		}
		
		sc.close();

	}

}
