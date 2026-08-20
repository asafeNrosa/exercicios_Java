package entities;

public class Contas {
	
	private Integer numero;
	private String titular;
	private Double saldo;
	private Double limiteSaque;
	
	public Contas() {
	}
	
	public Contas(Integer numero, String titular, Double saldo, Double limiteSaque) {
		this.numero = numero;
		this.titular = titular;
		this.saldo = saldo;
		this.limiteSaque = limiteSaque;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public Double getSaldo() {
		return saldo;
	}

	public Double getLimiteSaque() {
		return limiteSaque;
	}

	public void deposito (Double valor) {
		saldo += valor;
	}
	
	public void saque (Double valor) {
		if (valor > limiteSaque) {
			throw new IllegalArgumentException("Erro: O valor do saque excede o limite de saque.");
		}
		if (valor > saldo) {
			throw new IllegalArgumentException("Erro: Saldo insuficiente para realizar o saque.");
		}
		saldo -= valor;
	}

}
