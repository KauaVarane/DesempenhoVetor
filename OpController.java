/*
 * Fazer uma aplicação Java em Eclipse que tenha uma operação que receba um vetor de 1000
 * posições inteiras (Preencher todas as posições com valor 0) e gere o tempo gasto, em
 * Segundos, para percorrer o vetor. Repetir para 10000 e 100000 posições. A aplicação deve
 * ter uma classe de controle com métodos para operações e uma classe de visão que instancie
 * a classe de controle para a comunicação. A resposta da tarefa deve ser o print do console
 * com cada tempo.
 */

package Controller;

public class OpController {

	public OpController() {
		super();
	}
	public double calcularTempo(int tamanho) {
		int[] vetor = new int[tamanho];
		for (int i = 0; i < vetor.length; i++) {
			vetor[i] = 0;
		}
		double inicio = System.nanoTime();
		for (int valor : vetor) {
			int aux = valor; 
		}
		double fim = System.nanoTime();
		double tempoSegundos = (fim - inicio)/Math.pow(10, 9);
		return tempoSegundos;
	}
}