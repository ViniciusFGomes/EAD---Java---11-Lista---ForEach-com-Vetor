package Lista11_Array_ForEach;

import java.util.Scanner;

public class Atv9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Character[] letras=new Character[20];
        int cont=0;
        for (int i=0;i< letras.length;i++){
            System.out.println("Escreva uma letra para fica na "+(i+1)+"° posiçao:");
            letras[i]=sc.next().charAt(0);
        }
        for (Character vogal:letras){
            if (vogal=='a'||vogal=='e'||vogal=='i'||vogal=='o'||vogal=='u'){
                cont++;
            }
        }
        System.out.println("A quantidade de vogais escritas são de "+cont+" vogais");
        sc.close();
    }

}
