import java.util.Scanner;
//JOSEPH ALI GALARRAGA JIMENEZ

public class Exercicio5 {
    public static void main(String[] args) {


        System.out.println("EXERCÍCIO 5 - Leia vetores A e B de mesmo tamanho. \n" +
                "construa o vetor C, de mesmo tamanho;\n" +
                "cujo elementos de C são a subtração dos elementos de A por B;" +
                "Mostre C.\n");

        Scanner leitor = new Scanner(System.in);
        int[] A = new int[5];
        int[] B = new int[5];
        int[] C = new int[5];

        System.out.println("Digite 5 números para o vetor A:\n");
        for (int i = 0; i < 5; i++) {
            System.out.printf("num%d: ",i+1);
            A[i] = leitor.nextInt();
        }

        System.out.println("\nDigite 5 números para o vetor B:\n");
        for (int i = 0; i < 5; i++) {
            System.out.printf("num%d: ",i+1);
            B[i] = leitor.nextInt();
        }


        for (int i = 0; i < 5; i++) {
            C[i] = A[i] - B[i];
        }

        System.out.println("\nElementos do vetor C (A - B):");
        for (int i = 0; i < 5; i++) {
            System.out.printf("\nC[%d] = %d", i, C[i]);
        }
    }
}