package ifEElse;

import java.util.Scanner;

public class DataDeNascimento {
	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		
		int Ano;
		
		System.out.println("Informe o ano em que você nasceu (a partir de 1946)");
		Ano = ler.nextInt();
		ler.close();
		
		if (Ano >= 1946) {
			System.out.println("Você é da geração Baby Boomer");
		}
		else if (Ano >= 1965) {
			System.out.println("Você é da geração X");
		}
		else if (Ano >= 1981) {
			System.out.println("Você é da Geração Millennial");
		}
		else if (Ano >= 1997) {
			System.out.println("Você é da Geração Z");
		}
		else if (Ano <1946) { 
			System.out.println("Número Invalido");
	}
		else {
			System.out.println("Você é da Geração Alpha");
		}

	}
}
