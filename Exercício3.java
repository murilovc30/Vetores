package vetor;

import java.util.Scanner;

public class Exercício3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int[] vetor1= new int[5];
		int[] vetor2= new int[5];
		int[] vetor3= new int[10];
		
		for (int i =0; i<5; i++) {
			System.out.println("Informe o valor " + i+ ":");
			vetor1[i]= ler.nextInt();
		}
		for (int i =0; i<5; i++) {
			System.out.println("Informe o valor " + i+ ":");
			vetor2[i]= ler.nextInt();
		}
        for (int i = 0; i < 5; i++) {
            vetor3[5 + i] = vetor2[i];
	}
        for (int i = 0; i < 5; i++) {
        	vetor3[5 + i] = vetor1[i];
        	
        }
        System.out.println("Vetor final: ");
        
        for (int i = 0; i < 10; i++) {
            System.out.print(vetor3[i]);
       }
       ler.close();
	   }
}
