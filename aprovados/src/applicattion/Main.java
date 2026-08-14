package applicattion;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Digite quantos alunos irá cadastrar:");
		int n = sc.nextInt();
		sc.nextLine();
		int i=0;
		
		String nome[] = new String[n];
		double nota1[] = new double[n];
		double nota2[] = new double[n];
		double media[] = new double[n];
		
		for(i=0; i<n; i++) {
			System.out.println("Digite o nome e as notas 1 e 2 do "+ (i+1) +"o aluno.");
			nome[i] = sc.nextLine();
			nota1[i] = sc.nextDouble();
			nota2[i] = sc.nextDouble();	
			sc.nextLine();
		}
		
		for(i=0; i<n; i++) {
			media[i] =(nota1[i]+nota2[i])/2;
		}
		
		int alta = 0;
		
		System.out.println("Alunos aprovados: ");
		for(i=0; i<n; i++) {
			if(media[i]>=6) {
				alta = i;
				System.out.println(nome[alta]);
			}
		}
		
		
		
		
		sc.close();

	}

}
