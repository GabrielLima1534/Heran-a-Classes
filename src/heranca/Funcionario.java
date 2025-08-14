package heranca;

public class Funcionario {
	private String nome;
	private double salario;
	private String rg;
	
	public Funcionario(String nome, double salario, String rg) {
		super();
		this.nome = nome;
		this.salario = salario;
		this.rg = rg;
	}

	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
	this.nome = nome;
	}
	
	public double getSalario() {
		return salario;
	}
	

}
