package heranca;

public class main {

	public static void main(String[] args) {

		Engenheiro eng = new Engenheiro("Denis", 7000, "42517852x", 547821);
		
		System.out.println(eng.getNome());
		
		eng.setNome("Heitor");
		
		System.out.println(eng.getNome());
	}

}
