package application;

import java.util.Locale;
import java.util.Scanner;

public class program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Quantos números você vai digitar? ");
		int n = sc.nextInt();

		double vect[] = new double[n];

		for (int i = 0; i < n; i++) {
			System.out.println("Digite um número: ");
			vect[i] = sc.nextDouble();
		}

		double maiorNumero = vect[0];
		int posicao = 0;

		for (int i = 0; i < n; i++) {
			if (vect[i] > maiorNumero) {
				maiorNumero = vect[i];
				posicao = i;
			}
		}
		System.out.printf("Maior Valor = %.1f%n", maiorNumero);
		System.out.println("Posição do maior valor = " + posicao);

		sc.close();
	}
}
