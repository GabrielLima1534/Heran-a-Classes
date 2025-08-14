package eletrodomestico;

public class main {

	public static void main(String[] args) {
		
		Batedeira bated = new Batedeira("philco", 220, "preta", 500, 40);
		
		
		System.out.println(bated.getNome());
		
		bated.setNome("lg");
		
		System.out.println(bated.getNome());
		
		
		
	}

}
