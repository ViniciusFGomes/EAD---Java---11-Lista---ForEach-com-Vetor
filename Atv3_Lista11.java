public class Atv3_Lista11 {
    public static void main(String[] args) {
        int[] vetor = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        int par = 0;
        for (int numero : vetor) {
            if (numero % 2 == 0) {
                par++;
            }
        }
        System.out.println("Quantidade de números pares no vetor: " + par);

    }
}
