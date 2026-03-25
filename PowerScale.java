package ifEElse;

import java.util.Scanner;

public class PowerScale {
	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		
		int Força;
		String nome;
		
		
		System.out.println("Informe o nome do seu guerreiro");
		nome = ler.next();
		
		System.out.println("Informe a força de " +nome);
		Força = ler.nextInt();
		ler.close();
		
		if (Força <= 20) {
			System.out.println( nome+ " é iniciante");
		}
		else if (Força <= 50) {
			System.out.println( nome+ " é guerreiro");
		}
		else if (Força <= 80) {
			System.out.println( nome+ " é da Elite");
		}
		else if (Força <= 100) {
			System.out.println( nome+ " esse é Lendário");
		}
		else {
			System.out.println("Número inválido");
		}
		
	}

}
