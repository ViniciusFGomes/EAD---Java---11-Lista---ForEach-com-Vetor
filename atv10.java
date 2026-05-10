package listas;

import java.util.Scanner;

public class atv10lista11 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int[] numero = {5, 3, 8, 7, 6, 67, 5, 9, 10, 2, 0, 1, 67, 67, 67, 67, 4};

        System.out.println("Digite um número para verificar quantas vezes ele aparece: ");
        int duplicata = sc.nextInt();
        int contador = 0;

        for (int numeros : numero) {
            if (numeros == duplicata) {
                contador++;
            }
        }
        System.out.println("O número " + duplicata +
                " aparece " + contador + " vez(es) no vetor.");

        sc.close();
    }
}
