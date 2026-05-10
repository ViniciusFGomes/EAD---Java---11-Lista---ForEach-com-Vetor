package listas;

import java.util.Scanner;

public class atv7lista11 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[10];
        double soma = 0;
        double media;
        int acimaMedia = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextDouble();
        }
        for (double numero : numeros) {
            soma += numero;
        }
        media = soma / numeros.length;

        for (double numero : numeros) {
            if (numero > media) {
                acimaMedia++;
            }
        }
        System.out.printf("Média = %.2f%n", media);
        System.out.println("Quantidade acima da média = " + acimaMedia);

        sc.close();
    }
}