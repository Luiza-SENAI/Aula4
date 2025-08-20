package Aula4;

import java.util.Scanner;

public class ObjetoBanco {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		Banco conta = new Banco();
		
		conta.setTipo("corrente");
		conta.setSaldo(0);
		conta.setId(2345643);
		
		//System.out.println(conta.getId());
		//System.out.println(conta.getTipo());
		//System.out.println();
		//System.out.println(conta.getSaldo());
		//System.out.println();
		
		System.out.println("adicione o valor que vc deseja depositar:  ");
		conta.deposito(ler.nextDouble());
		
		
		System.out.println(conta.getId());
		System.out.println(conta.getTipo());
		System.out.println();
		System.out.println("seu saldo é de " + conta.getSaldo());

	}

}
