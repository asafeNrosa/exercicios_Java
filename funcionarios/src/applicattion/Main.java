package applicattion;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Funcionarios;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<Funcionarios> lista = new ArrayList<>();
		
		System.out.print("Quantos funcionários serão cadastrados?");
		int n = sc.nextInt();
		
		for(int i=0; i<n; i++) {
			System.out.println("Funcionário "+ (i+1));
			System.out.print("Digite o número do Id: ");
			Integer id = sc.nextInt();
			sc.nextLine();
			System.out.println("Digite o nome do funcionário: ");
			String nome = sc.nextLine();
			System.out.println("Digite o valor do salário do funcionário: ");
			Double salario = sc.nextDouble();
			
			Funcionarios funcionario = new Funcionarios(id, nome, salario);
			lista.add(funcionario);
			
		}
		
		System.out.println();
		System.out.print("Qual funcionário terá alteração no salario? (Id)");
		int idAlteracao = sc.nextInt();
		
		Integer pos = posicao(lista, idAlteracao);
		
		if(pos==null) {
			System.out.println("Id inexistente. Operação abortada.");
			}
		else {
			System.out.println("Qual o valor em porcentagem da alteração?");
			double porcentagem = sc.nextDouble();
			lista.get(pos).aumentarSalario(porcentagem);
		}
		System.out.println();
		System.out.println("Lista de funcionários atualizada:");
		for(Funcionarios x : lista) {
			System.out.println(x);
		}
		
		sc.close();
		
	}
	public static Integer posicao (List<Funcionarios> lista, int id) {
		for (int i=0; i<lista.size(); i++) {
			if(lista.get(i).getId()==id) {
				return i;
			}
		}
		return null;
	}
	public static boolean existeId(List<Funcionarios> lista, int id) {
		return posicao(lista, id) != null;
	}

}
