package num;

import java.util.Scanner;

public class Verificação {
	public static void main(String[] args) {

		Scanner Scanner = new Scanner(System.in);

		double porcentagem;
		double volume;
		double agua;

		// PROCESSO

		System.out.println("informe a porcentagem de agua da garrafa ");
		java.util.Scanner ler = null ;
		agua = ler.nextDouble();

		ler.close();

		if (agua < 20) {
			System.out.println("o foguete vai explodir");
		} else if (agua > 60) {
			System.out.println("muito pesado");
		} else if (agua > 50) {
			System.out.println("aceitavel");
		} else if (agua > 30) {
			System.out.println("ideal");

		} else {
			System.out.println("aceitavel");

		}

	}

}
