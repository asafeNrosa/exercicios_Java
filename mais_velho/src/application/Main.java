package application;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Quantas pessoas você irá cadastrar?");
		int n = sc.nextInt();
		sc.nextLine();
		
		int idade[] = new int[n];
		String nome[] = new String[n];
		
		for (int i=0; i<n; i++) {
			System.out.println("Digite o nome da "+ (i+1) +"a pessoa:");
			nome[i] = sc.nextLine();
			System.out.println("Digite a idade da "+ (i+1) +"a pessoa:");
			idade[i] = sc.nextInt();
			sc.nextLine();
			}
		
		System.out.println("\nCadastro realizado:");
        for (int i = 0; i < n; i++) {
            System.out.println(nome[i] + " - " + idade[i] + " anos");
        }
		
        int maisVelho = 0;
        int indiceMaisVelho = 0;
        
        for(int i=0; i<n; i++) {
        	if(idade[i] > maisVelho) {
        		maisVelho = idade[i];
        		indiceMaisVelho = i;
        	}
        }
        
        System.out.println("O nome da pessoa mais velha é " + nome[indiceMaisVelho]);
		
		
		
		sc.close();
		

	}

}
