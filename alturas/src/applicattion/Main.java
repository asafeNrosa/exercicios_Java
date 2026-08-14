package applicattion;

import java.util.Locale;
import java.util.Scanner;

import entities.Pessoas;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Quantas pessoas serão adicionadas?");
		int n = sc.nextInt();
		sc.nextLine();
		
		Pessoas[] cadastro = new Pessoas[n];
		
		for(int i =0; i<cadastro.length; i++) {
			System.out.println("Dados da "+(i+1) +"a pessoa:");
			System.out.print("Nome: ");
			String nome = sc.nextLine();
			System.out.print("Idade: ");
			int idade = sc.nextInt();
			System.out.print("Altura: ");
			double altura = sc.nextDouble();
			sc.nextLine();
			cadastro[i] = new Pessoas(nome, idade, altura);
		}
		
		double soma = 0;
		
		for(int i=0; i<cadastro.length; i++) {
			soma += cadastro[i].getAltura();
		}
		
		double media = soma/cadastro.length;
		
		System.out.println("A média de altura é "+ media);
		
		int menoresDe16 = 0;
		
		
		for(int i=0; i<cadastro.length; i++) {
			if(cadastro[i].getIdade()<16){
				menoresDe16++;
			}
		}
		
		double porcentagem = (menoresDe16*100.0)/cadastro.length;
		System.out.printf("A porcentagem das pessoas menores de 16 anos é de %.2f%%%n", porcentagem);
		
		for(int i=0; i<cadastro.length; i++) {
			if(cadastro[i].getIdade()<16) {
				System.out.println(cadastro[i].getNome());
			}
		}		
		sc.close();
	} 
	

}
