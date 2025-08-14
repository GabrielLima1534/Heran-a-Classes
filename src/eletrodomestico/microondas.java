package eletrodomestico;

public class microondas extends Eletrodomestico{
	
	private int capacidade;

	public microondas(String nome, int tensao, String cor, double preco, int capacidade) {
		super(nome, tensao, cor, preco);
		this.capacidade = capacidade;
	}

	public int getCapacidade() {
		return capacidade;
	}

	public void setCapacidade(int capacidade) {
		this.capacidade = capacidade;
	}
	
	
}
