package vetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercício6 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

	    ArrayList<Integer> numeros = new ArrayList<>();

	    for (int i = 0; i < 5; i++) {

	    	System.out.print("Digite um número: ");
	    	numeros.add(ler.nextInt());
	    }

	    boolean todosPositivos = true;

	    for (int numero : numeros) {

	     if (numero < 0) {
	    	 todosPositivos = false;
	     }
	     }

	        
	     if (todosPositivos) {
	    	 System.out.println("\nTodos os números são positivos.");
	        } else {
	            System.out.println("\nNem todos os números são positivos.");
	        }
	        ler.close();

	

	}

}
