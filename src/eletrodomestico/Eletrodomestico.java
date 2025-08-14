package eletrodomestico;

public class Eletrodomestico {
	
	private String nome;
	private int tensao;
	private String cor;
	private double preco;
	public Eletrodomestico(String nome, int tensao, String cor, double preco) {
		this.nome = nome;
		this.tensao = tensao;
		this.cor = cor;
		this.preco = preco;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getTensao() {
		return tensao;
	}
	public void setTensao(int tensao) {
		this.tensao = tensao;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public double getPreco() {
		return preco;
	}
	public void setPreco(double preco) {
		this.preco = preco;
	}
	
	

}
