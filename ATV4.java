package org.example;

import java.util.Scanner;

public class ATV4 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];
        for (int i = 0; i < 8; i++) {
            System.out.println("digite 8 notas (exe:1,0)");
            notas[i] = sc.nextDouble();
        }
        for (double obj : notas) {
            if (obj < 5.0) {
                System.out.println("As notas abaixo de 5,0 é: " + obj);
            }
        }
        System.out.println("Nenhuma nota abaixo de 5,0");
        sc.close();
    }
}
