package ifEElse;

import java.util.Scanner;

public class MMA {
 public static void main(String[] args) {
	Scanner ler = new Scanner (System.in);
	
	String Genero;
	Double Peso;
	
	System.out.println("Informe o seu gênero (M/F)");
	Genero = ler.next();
	
	System.out.println("Informe o seu peso");
	Peso = ler.nextDouble();
	ler.close();
	

	if (Genero.equals("M")) {
		
		if (Peso <= 56.7) {
			System.out.println("Você é Peso Mosca");
		}
		else if (Peso <= 61.2) {
			System.out.println("Você é Peso Galo");
		}
		else if (Peso <= 65.8) {
			System.out.println("Você é Peso Pena");
		}
		else if (Peso <= 70.3) {
			System.out.println("Você é Peso Leve");
		}
		else if (Peso <= 77.1) {
			System.out.println("Você é Peso Meio-Médio");
		}
		else if (Peso <= 83.9) {
			System.out.println("Você é Peso Médio");
		}
		else if (Peso <= 93) {
			System.out.println("Você é Peso Meio-Médio");
		}
		else {
			System.out.println("Você é Peso Pesado");
		}
	}
	else if (Genero.equals("F")) {
		if (Peso <= 52.2) {
			System.out.println("Você é Peso Palha");
		}
		else 
			System.out.println("Não adequada");
	}
	else {
		System.out.println("Gênero inválido");
	}
}
}
