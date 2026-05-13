package vetor;

import java.util.ArrayList;

public class Exercício4 {

	public static void main(String[] args) {
		ArrayList<Integer> valores = new ArrayList<Integer>();
		
		valores.add(1);
		valores.add(2);
		valores.add(3);
		valores.add(4);
		valores.add(5);
		
		int soma = 0;
		
		for (int i=0; i < valores.size(); i++) {
			soma += valores.get(i);
		}
		System.out.println(soma);

	}

}
