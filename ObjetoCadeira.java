package Aula4;

public class ObjetoCadeira {

	public static void main(String[] args) {
		
		
		Cadeira cadeira1 = new Cadeira();
		Cadeira cadeira2 = new Cadeira();
		
		cadeira1.setMaterial("plastico");
		cadeira1.setCor("cinza");
		cadeira1.setAssento("sem almofada");
		cadeira1.setApoios("3 pés");
		
		cadeira2.setMaterial("couro");
		cadeira2.setCor("preta");
		cadeira2.setAssento("almofadada");
		cadeira2.setApoios("4 pés");
		
		System.out.println();
		System.out.println(cadeira1.getMaterial());
		System.out.println(cadeira1.getCor());
		System.out.println(cadeira1.getAssento());
		System.out.println(cadeira1.getApoios());
		System.out.println();
		System.out.println(cadeira2.getMaterial());
		System.out.println(cadeira2.getCor());
		System.out.println(cadeira2.getAssento());
		System.out.println(cadeira2.getApoios());
		
		
		
		
	}
	
	

}
