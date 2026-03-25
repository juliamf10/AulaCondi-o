package num;

import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhar {

	
	
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random ale = new Random();
		
		int numAle, numDig;
		
		System.out.println("informe um numero de 1 a 10...");
		numDig = ler.nextInt();
		ler.close();
		numAle = ale.nextInt(10) + 1;
		
		if (numAle == numDig) {
			System.out.println("Parabéns voce acertou!!!");
			
		} else {
			System.out.println("infelizmente voce errou o numero era: "+numAle);
		}
		
		
	}
	
}

