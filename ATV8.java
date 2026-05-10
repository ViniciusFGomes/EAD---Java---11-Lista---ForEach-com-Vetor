package org.example;

import java.util.Scanner;

public class ATV8 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] palavra = new String[10];
        for (int i = 0; i < palavra.length; i++) {
            System.out.println("Digite 10 palavras");
            palavra[i] = sc.nextLine();
        }
        System.out.println("palavras com mais de 5 letras");
        for (String obj : palavra) {
            if (obj.length() > 5) {
                System.out.println(obj);
            }


        }
        sc.close();

    }
}
