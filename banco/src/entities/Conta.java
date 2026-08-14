package entities;

public class Conta{
	
	private int numConta;
	private String titular;
	private double saldo;
	
	public Conta(int numConta, String titular) {
		this.numConta = numConta;
		this.titular = titular;
	}

	public Conta(int numConta, String nome, double depositoInicial) {
		this.numConta = numConta;
		this.titular = nome;
		deposito(depositoInicial);
	}

	public int getNumConta() {
		return numConta;
	}


	public String getNome() {
		return titular;
	}

	public void setNome(String nome) {
		this.titular = nome;
	}

	public double getSaldo() {
		return saldo;
	}

	public void deposito (double valor) {
		saldo+= valor;
	}
	
	public void saque (double valor) {
		saldo-=valor+5.0;
	}
	
	public String toString() {
		return "Conta " + numConta + ", Titular: " + titular +", Saldo: R$ " + String.format("%.2f",saldo);
	}
	
}
