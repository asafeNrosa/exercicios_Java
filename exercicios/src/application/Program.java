package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
	
	public static void main (String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite o tamanho do array: "); 
		int n = sc.nextInt();
		sc.nextLine();
		
		if(n<=10) {
			System.out.println("Digite os " + n +" números, positivos ou negativos: ");
			
			int numeros[] = new int[n];
			for(int i=0; i<n; i++) {
				numeros[i] = sc.nextInt();
				sc.nextLine();
			}
			
			for(int i=0; i<n; i++) {
				if(numeros[i]<0) {
					System.out.println("Numero negativo: ");
					System.out.println(numeros[i]);
				}
			}
		}else {
			System.out.println("O valor não está permitido.");
		}
		
		
		sc.close();
	}

}
