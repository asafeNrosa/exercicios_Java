package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Calculadora de inteiros.");
		System.out.println("Para iniciarmos, escolha a operação desejada:");
		
		int operacao = 0;
		
		do {
			
			System.out.println("1 - Soma");
			System.out.println("2 - Subtração");
			System.out.println("3 - Multiplicação");
			System.out.println("4 - Divisão");
			System.out.println("5 - Porcentagem");
			System.out.println("6 - Raiz quadrada");
			System.out.println("7 - Potência");
			System.out.println("8 - Sair");
			
			
			operacao = sc.nextInt();
		
				
			switch (operacao) {
				case 1:
					System.out.println("Você escolheu a operação de soma.");
					System.out.print("Digite o primeiro número:");
					int num1 = sc.nextInt();
					System.out.print("Digite o segundo número:");
					int num2 = sc.nextInt();
					int soma = num1 + num2;
					System.out.println("O resultado da soma é: " + soma);
					System.out.println("----------------------------------------");
					break;
				
				case 2:
					System.out.println("Você escolheu a operação de subtração.");
					System.out.print("Digite o primeiro número:");
					num1 = sc.nextInt();
					System.out.print("Digite o segundo número:");
					num2 = sc.nextInt();
					int subtracao = num1 - num2;
					System.out.println("O resultado da subtração é: " + subtracao);
					System.out.println("----------------------------------------");
					break;
					
				case 3:
					System.out.println("Você escolheu a operação de multiplicação.");
					System.out.print("Digite o primeiro número:");
					num1 = sc.nextInt();
					System.out.print("Digite o segundo número:");
					num2 = sc.nextInt();
					int multiplicacao = num1 * num2;
					System.out.println("O resultado da multiplicação é: " + multiplicacao);
					System.out.println("----------------------------------------");
					break;
					
				case 4:
					System.out.println("Você escolheu a operação de divisão.");
					System.out.print("Digite o primeiro número:");
					num1 = sc.nextInt();
					System.out.print("Digite o segundo número:");
					num2 = sc.nextInt();
					if (num2 == 0) {
						System.out.println("Não é possível dividir por zero.");
					} else {
						double divisao = (double) num1 / num2;
						System.out.println("O resultado da divisão é: " + divisao);
						System.out.println("----------------------------------------");
					}
					break;
					
				case 5:
					System.out.println("Você escolheu a operação de porcentagem.");
					System.out.print("Digite o valor total:");
					double total = sc.nextDouble();
					System.out.print("Digite a porcentagem desejada:");
					double porcentagem = sc.nextDouble();
					double resultadoPorcentagem = (total * porcentagem) / 100;
					System.out.println("O resultado da porcentagem é: " + resultadoPorcentagem);
					System.out.println("----------------------------------------");
					break;
				
				case 6:
					System.out.println("Você escolheu a operação de raiz quadrada.");
					System.out.print("Digite o número:");
					double numero = sc.nextDouble();
					if (numero < 0) {
						System.out.println("Não é possível calcular a raiz quadrada de um número negativo.");
					} else {
						double raizQuadrada = Math.sqrt(numero);
						System.out.println("O resultado da raiz quadrada é: " + raizQuadrada);
						System.out.println("----------------------------------------");
					}
					break;
					
				case 7:
					System.out.println("Você escolheu a operação de potência.");
					System.out.print("Digite a base:");
					double base = sc.nextDouble();
					System.out.print("Digite o expoente:");
					double expoente = sc.nextDouble();
					double potencia = Math.pow(base, expoente);
					System.out.println("O resultado da potência é: " + potencia);
					System.out.println("----------------------------------------");
					break;
					
				case 8:
					System.out.println("Saindo da calculadora. Até logo!");
					break;
				}
		
		 

		}
	while (operacao != 8);
	}

}
