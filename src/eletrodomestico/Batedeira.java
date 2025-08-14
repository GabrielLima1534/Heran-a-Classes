package eletrodomestico;

public class Batedeira extends Eletrodomestico{
		
		private int potencia;


	public Batedeira(String nome, int tensao, String cor, double preco, int potencia) {
			super(nome, tensao, cor, preco);
			this.potencia = potencia;

	}

	public int getPotencia() {
		return potencia;
	}

	public void setPotencia(int potencia) {
		this.potencia = potencia;
	}

}
