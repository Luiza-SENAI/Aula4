package Aula4;

public class Banco {
	
	
	int id;
	String tipo;
	double saldo;
	double saque;
	double depositar;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	 public void sacar (double saque ) {
		 if (saldo >= saque) {
			 saldo -= saque;
		 }
		 else {
			 System.out.println("saldo indisponivel");
		 }
	 }
	public void deposito (double depositar) {
		saldo += depositar;
	}
	
	

}
