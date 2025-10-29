import java.util.Scanner;
//JOSEPH ALI GALARRAGA JIMENEZ

public class Exercicio4 {
    public static void main(String[] args) {


        System.out.println("EXERCÍCIO 4 - Leia 5 elementos em um vetor inteiro A. \n" +
                "construa um outro vetor B, de mesma dimensão de A;\n" +
                "sendo que, seus elementos são a multiplicação dos elementos de A por 3;" +
                "Mostre os elementos de B.\n");

        Scanner leitor = new Scanner(System.in);
        int[] elementosA = new int[5];
        int[] elementosB = new int[5];

        System.out.println("Digite 5 numeros para A: ");
        for (int i = 0; i < 5; i++){
            System.out.printf("num %d = ", i+1);
            elementosA[i] = leitor.nextInt();
        }

        System.out.println("Multiplicando os numeros para B: ");
        for (int i = 0; i < 5; i++ ){
            elementosB[i] = elementosA[i] * 3;
        }

        System.out.println("Valores de B: ");
        for (int i = 0; i < 5; i++) {
            System.out.printf("\nnum %d = %d", i + 1, elementosB[i]);
        }



    }
}