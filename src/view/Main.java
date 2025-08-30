package view;

import controller.ThreadVetor;

public class Main {
	public static void main (String[] args) {
		
		int[] vet = new int[1000];
		
		for (int i = 0 ; i < vet.length ; i++) {
			vet[i] = (int) (Math.random() * 100) + 1;
		}
		
		ThreadVetor t1 = new ThreadVetor(vet, 1);
		t1.start();
		ThreadVetor t2 = new ThreadVetor(vet, 2);
		t2.start();
	}
}
