package entities;

public class Pf extends DadosComuns {
	
	private Double gastosSaude;
	
	public Pf() {
		super();
	}
	
	public Pf(String nome, Double rendaAnual, Double gastosSaude) {
		super(nome, rendaAnual);
		this.gastosSaude = gastosSaude;
	}

	public Double getGastosSaude() {
		return gastosSaude;
	}

	public void setGastosSaude(Double gastosSaude) {
		this.gastosSaude = gastosSaude;
	}
	
	@Override
	public double imposto() {
		double imposto;
		
		if (getRendaAnual() < 20000.0) {
			imposto = getRendaAnual() * 0.15 - (gastosSaude /2);
		} else {
			imposto = getRendaAnual() * 0.25 - (gastosSaude /2);
		}
		
		if (imposto < 0) {
			imposto = 0.0;
		}
		
		return imposto;
	}

	
}
