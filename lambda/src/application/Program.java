package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.stream.Collectors;

import entities.Employee;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Direcione o caminho para o arquivo: ");
		String arquivo = sc.nextLine();
		
		try ( BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
		
		List<Employee> lista = new ArrayList<>();
		
		String linha = br.readLine();
		while(linha != null) {
			String[] campos = linha.split(",");
			lista.add(new Employee(campos[0], campos[1], Double.parseDouble(campos[2])));
			linha = br.readLine();
		}
		
		System.out.print("Entre com o valor do salário para realizar a filtragem: ");
		double salario = sc.nextDouble();
		
		List<String>emails = lista.stream()
				.filter(x -> x.getSalary()> salario)
				.map(x -> x.getEmail())
				.sorted()
				.collect(Collectors.toList());
		
		System.out.println("Email dos funcionários que rebem mais que R$ " + String.format("%.2f", salario)+": ");
		emails.forEach(System.out::println);
		
		double soma = lista.stream()
				.filter(x -> x.getName().toUpperCase().startsWith("M"))
				.map(x -> x.getSalary())
				.reduce(0.0,(x,y) -> x + y);
		
		System.out.println("A soma do salário dos funcionários cujo nome se inicia com M é: R$ " + String.format("%.2f", soma));
		
		
		}
		catch(IOException e) {
			System.out.println("Erro: "+ e.getMessage());
		}
		
		sc.close();

	}

}
