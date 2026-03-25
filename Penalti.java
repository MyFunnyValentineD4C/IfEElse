package ifEElse;

import java.util.Random;
import java.util.Scanner;

public class Penalti {
	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		Random goleiro = new Random();
		
		int chute;
		int defesa = goleiro.nextInt(3) +1;
		
		System.out.println("Escolha onde você irá chutar");
		chute = ler.nextInt();
		ler.close();
		
		if (chute == defesa) {
			System.out.println("O goleiro defendeu");
		}

		else if (chute >=1 && chute <= 3 && chute != defesa) {
			System.out.println("Marcou um gol");
		}
		else {
			System.out.println("Errou o gol");
		}
	}

}
