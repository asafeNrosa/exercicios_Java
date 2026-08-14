package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Produtos;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		
		Produtos[] vetor = new Produtos[n];
		
		for(int i=0; i<vetor.length; i++) {
			sc.nextLine();
			String nome = sc.nextLine();
			double preco = sc.nextDouble();
			vetor[i] = new Produtos(nome, preco);
		}
		
		double soma =0.0;
		for(int i=0; i<vetor.length; i++) {
			soma+= vetor[i].getPreco();
		}
		double media= soma/n;
		
		System.out.println("A media de preço dos produtos é de " + media);
		
		sc.close();
		

	}

}
