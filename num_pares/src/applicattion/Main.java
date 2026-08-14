package applicattion;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Quantos valores serão inseridos?");
		int n = sc.nextInt();
		
		int[] vetor = new int[n];
		
		for (int i=0; i<n; i++) {
			System.out.println("Digite um numero: ");
			vetor[i] = sc.nextInt();
		}
		
		int quantPares = 0;
		
		for (int i=0; i<n;i++) {
			if(vetor[i]%2 == 0) {
				System.out.println("O numero "+ vetor[i] +" é par.");
				quantPares++;
			}
		}
		System.out.println("A quantidade de numeros pares é de "+quantPares);
		
		
		sc.close();
		
	}

}
