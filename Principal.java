package View;

import Controller.OpController;

public class Principal {

	public static void main(String[] args) {

		OpController op = new OpController();
		double tempo1 = op.calcularTempo(1000);
		double tempo2 = op.calcularTempo(10000);
		double tempo3 = op.calcularTempo(100000);
		System.out.println("Tempo para 1.000 posições: " + tempo1 + " segundos");
		System.out.println("Tempo para 10.000 posições: " + tempo2 + " segundos");
		System.out.println("Tempo para 100.000 posições: " + tempo3 + " segundos");
	}
}