import java.util.Scanner;

public class Atv1_Lista11 {
    static void main() {
            int[] vetor = {50,100, 150, 200, 250, 300, 350, 400, 450, 500} ;
            int soma = 0;
            Scanner leitor = new Scanner(System.in);

            for (int n : vetor){
                soma+=n;
            }
        System.out.println("O resultado  da soma:"  +soma);


    }
}
