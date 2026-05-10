package atividades.lista11;

import java.util.Arrays;
import java.util.Scanner;

public class atv6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[12];

        for (int i=0;i<12;i++){
            n[i]=sc.nextInt();
        }

        int maior =n[0];
        int menor=n[0];


        for (int obj : n){

            if (obj>maior){
                maior=obj;
            }else if (obj<menor){
                menor=obj;
            }
        }
        System.out.println(Arrays.toString(n));
        System.out.println("MAIOR:"+ maior);
        System.out.println("MENOR:"+ menor);
        sc.close();
    }
}
