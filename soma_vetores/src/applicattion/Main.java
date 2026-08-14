package applicattion;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Quantos valores serão adicionados em cada vetor?");
		int n = sc.nextInt();
		
		double vetor1[]= new double[n];
		
		System.out.println("Digite os números do primeiro array:");
		for(int i=0; i<vetor1.length; i++) {
			vetor1[i] = sc.nextDouble();
			}
		
		System.out.println("Digite os números do seguindo array:");
		
		double vetor2[]= new double[n];
		
		for (int i=0; i<vetor2.length; i++) {
			vetor2[i] = sc.nextDouble();
		}
		
		double vetor3[]= new double[n];
		
		for(int i=0;i<vetor1.length; i++) {
			vetor3[i]= vetor1[i]+vetor2[i];
		}
		
		System.out.println("O primeiro array é:");
		for(int i=0; i<vetor1.length; i++) {
			System.out.print(vetor1[i] +" ");
		}
		System.out.println();
		System.out.println("O segundo array é:");
		for(int i=0; i<vetor2.length; i++) {
			System.out.print(vetor2[i] +" ");
		}
		System.out.println();
		System.out.println("A soma dos numeros resultam no array:");
		for(int i=0; i<vetor3.length; i++) {
			System.out.print(vetor3[i] +" ");
		}
		
	
		
		sc.close();

	}

}
