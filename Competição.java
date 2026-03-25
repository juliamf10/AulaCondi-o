package num;

import java.util.Scanner;

public class Competição {
	public static void main(String[] args) {
 
		Scanner ler = new Scanner(System.in);
	int distancia;
	
	//PROCESSO
	
	System.out.println("informe a distancia");
	distancia = ler.nextInt();
	
	ler.close();
	
	if (distancia < 50) { 
	System.out.println("sem medalha");
	}
	else if (distancia  < 100) {
		System.out.println("bronze");
		}
	else if (distancia < 150) {
		System.out.println("prata");
	}
	else {
		System.out.println("ouro");
	}
} 
}
