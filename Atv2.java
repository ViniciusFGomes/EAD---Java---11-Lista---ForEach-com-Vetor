package Lista11_Array_ForEach;

import java.util.Scanner;

public class Atv2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String[]cidades= new String[5];
        for (int i=0;i< cidades.length;i++){
            System.out.println("Escreva o nome da cidade numero "+(i+1)+": ");
        cidades[i]=sc.nextLine();}
        for (String cid:cidades){
            System.out.println(cid);
        }
        sc.close();
    }
}
