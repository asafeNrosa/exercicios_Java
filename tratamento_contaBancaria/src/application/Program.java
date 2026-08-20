package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Contas;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		
		
		System.out.println("Entre com os dados da conta." );
		System.out.print("Número da conta: ");
		int numero = sc.nextInt();
		sc.nextLine();
		System.out.print("Titular da conta: ");
		String titular = sc.nextLine();
		System.out.print("Saldo inicial: ");
		double saldo = sc.nextDouble();
		
		
		double limiteSaque = saldo/2;
		
		Contas conta = new Contas(numero, titular, saldo, limiteSaque);
		
		System.out.print("\nEntre com um valor para saque: ");
		double valorSaque = sc.nextDouble();
		
		try {
			conta.saque(valorSaque);
			System.out.println("Saque realizado com sucesso!");
		} 
		catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.print("\nSaldo atual: " + conta.getSaldo());
		
		sc.close();

	}

}
