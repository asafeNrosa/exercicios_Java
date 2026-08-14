package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.DadosComuns;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<DadosComuns> lista = new ArrayList<>();
		
		System.out.print("Entre com o número de pessoas a serem cadastradas: ");
		int n = sc.nextInt();
		
		for(int i=1; i<=n; i++) {
			System.out.println("Dados da #" + i + " pessoa:");
			System.out.print("Pesso Física ou Pessoa Jurídica? (f/j) ");
			char tipo = sc.next().charAt(0);
			sc.nextLine();
			System.out.print("Nome: ");
			String nome = sc.nextLine();
			System.out.print("Renda Anual: ");
			double rendaAnual = sc.nextDouble();
			
			if(tipo == 'f') {
				System.out.print("Gastos com saúde: ");
				double gastosSaude = sc.nextDouble();
				lista.add(new entities.Pf(nome, rendaAnual, gastosSaude));
				
			}else {
				System.out.print("Número de empregados: ");
				int numeroFuncionarios = sc.nextInt();
				lista.add(new entities.Pj(nome, rendaAnual, numeroFuncionarios));
			}
		}
		
		System.out.println();
		System.out.println("Impostos pagos:");
		lista.forEach(pessoa -> System.out.println(pessoa.getNome() + ": $ " + String.format("%.2f", pessoa.imposto())));
		System.out.println();
		System.out.print("Total de impostos: $ " + String.format("%.2f", lista.stream().mapToDouble(pessoa -> pessoa.imposto()).sum()));
		
		
		sc.close();

	}

}
