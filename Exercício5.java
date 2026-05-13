package vetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercício5 {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		ArrayList<Integer> valores = new ArrayList<Integer>();
		
		for (int i = 0; i < 5; i++) {
			System.out.println("Digite um valor:");
			valores.add(ler.nextInt());
		}
		
		System.out.println("Números pares: ");
		
		for (int valor : valores) {
			
			if (valor % 2 == 0) {
				System.out.println(valor);
			}
			
		}
		
	}

}
