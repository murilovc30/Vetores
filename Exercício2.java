package vetor;

import java.util.Scanner;

public class Exercício2 {

	public static void main(String[] args) {
		int números[] = new int[5];
		int soma = 0;
		
		Scanner ler = new Scanner(System.in);
		
		for (int i =0; i<5; i++) {
			System.out.println("Informe um valor " + i+ ":");
			números[i]= ler.nextInt();
			
			soma += números[i];
		}
		System.out.println("A soma dos valores é" + soma);
		}
		

	

}
