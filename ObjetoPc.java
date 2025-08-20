package Aula4;

public class ObjetoPc {

	public static void main(String[] args) {
		
		Pc pc1 = new Pc();
		Pc pc2 = new Pc();
		
		pc1.setTipo("trabalho");
		pc1.setTeclado("membrana");
		pc1.setMouse("com fio");
		pc1.setMonitor("LED");
		pc1.setMarca("Dell");
		pc1.setGB("512GB");
		pc1.setGabinete("Mid Tower");
		
		pc2.setTipo("gamer");
		pc2.setTeclado("mecanico");
		pc2.setMouse("sem fio");
		pc2.setMonitor("curvado");
		pc2.setMarca("Samsung");
		pc2.setGB("1T");
		pc2.setGabinete("Full Tower");
	
	System.out.println();
	System.out.println(pc1.getTipo());
	System.out.println(pc1.getMarca());
	System.out.println(pc1.getGB());
	System.out.println(pc1.getMonitor());
	System.out.println(pc1.getGabinete());
	System.out.println(pc1.getTeclado());
	System.out.println(pc1.getMouse());
	System.out.println();
	System.out.println(pc2.getTipo());
	System.out.println(pc2.getMarca());
	System.out.println(pc2.getGB());
	System.out.println(pc2.getMonitor());
	System.out.println(pc2.getGabinete());
	System.out.println(pc2.getTeclado());
	System.out.println(pc2.getMouse());
	
	
	}
	
	
	

}
