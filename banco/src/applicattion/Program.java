package applicattion;

import java.util.Locale;
import java.util.Scanner;

import entities.Conta;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Conta conta;
		
		System.out.print("Insira o número da conta: ");
		int numConta = sc.nextInt();
		
		System.out.print("Insira o nome do titular: ");
		sc.nextLine();
		String titular = sc.nextLine();
		
		System.out.print("Você fará um depósito inicial? (y/n) ");
		char resposta = sc.next().charAt(0);
		if(resposta == 'y') {
			System.out.print("Qual o valor do depósito? ");
			double depositoInicial = sc.nextDouble();
			
			conta = new Conta(numConta, titular,depositoInicial);
		}else {
			conta = new Conta(numConta, titular);
		}
		
		System.out.println();
		System.out.println("Dados da conta: ");
		System.out.print(conta);		
		
		System.out.println();
		System.out.print("Insira o valor do depósito: ");
		double valorDeposito = sc.nextDouble();
		conta.deposito(valorDeposito);
		
		System.out.println("Valor de saldo atualizado: ");
		System.out.print(conta);
		
		System.out.println();
		System.out.println("Insira o valor do saque: ");
		double valorSaque = sc.nextDouble();
		conta.saque(valorSaque);
		
		System.out.println("Valor de saldo atualizado: ");
		System.out.print(conta);
		
		
		sc.close();

	}

}
