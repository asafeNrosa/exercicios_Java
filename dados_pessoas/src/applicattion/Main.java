package applicattion;

import java.util.Locale;
import java.util.Scanner;

public class Main {
	public static void main (String args[]) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Quantas pessoas?");
		int n= sc.nextInt();
		
		double altura[] = new double[n];
		String genero[] = new String[n];
		
		for (int i=0; i<n; i++) {
			System.out.println("Defina a altura da "+ (i+1)+"a pessoa:");
			altura[i] = sc.nextDouble();
			sc.nextLine();
			System.out.println("Defina o genero da pessoa: (M/F)");
			genero[i]=sc.nextLine();
		}
		
		double menorAltura = altura[0];
		double maiorAltura = altura[0];
		double somaAlturaMulheres = 0;
		int numMulheres = 0;
		int numHomens = 0;
				
		for (int i=0; i<n; i++) {
			if(menorAltura>altura[i]) {
				menorAltura=altura[i];
			}
			if(maiorAltura<altura[i]) {
				maiorAltura=altura[i];
			}
			if (genero[i].equalsIgnoreCase("F")) {
                somaAlturaMulheres += altura[i];
                numMulheres++;
            } else if (genero[i].equalsIgnoreCase("M")) {
                numHomens++;
            }
		}
		
		double mediaAlturaMulheres = (numMulheres > 0) ? somaAlturaMulheres / numMulheres : 0;
		
		System.out.println("A menor altura é: "+menorAltura);
		System.out.println("A maior altura é: "+maiorAltura);
		if (numMulheres > 0) {
            System.out.printf("A média das alturas das mulheres é: %.2f%n", mediaAlturaMulheres);
        } else {
            System.out.println("Nenhuma mulher cadastrada.");
        }
        System.out.println("Número de homens: " + numHomens);
			
        sc.close();
	}

}
