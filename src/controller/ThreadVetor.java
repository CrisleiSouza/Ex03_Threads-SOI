package controller;

public class ThreadVetor extends Thread{
	
	private int[] vet;
	private int n;
	
	public ThreadVetor(int[] vet, int n) {
		this.vet = vet;
		this.n = n;
	}
	
	@Override
	public void run() {
		percorreVetor();
	}
	
	private void percorreVetor() {
		if (n % 2 == 0) {
			double tempoInicial = System.nanoTime();
			for (int i = 0 ; i < vet.length ; i++) {}
			double tempoFinal = System.nanoTime();
			double tempoTotal = (tempoFinal - tempoInicial) / Math.pow(10, 9);
			System.out.println("Tempo para percorrer o vetor com for: " + tempoTotal + "s");
		}
		else {
			double tempoInicial = System.nanoTime();
			for (int i : vet) {}
			double tempoFinal = System.nanoTime();
			double tempoTotal = (tempoFinal - tempoInicial) / Math.pow(10, 9);
			System.out.println("Tempo para percorrer o vetor com foreach: " + tempoTotal + "s");
		}
	}
}
