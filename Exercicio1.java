import java.util.Scanner;
//JOSEPH ALI GALARRAGA JIMENEZ

public class Exercicio1 {
    public static void main(String[] args) {


        System.out.println("EXERCÍCIO 1 - Leia 10 números inteiros do usuário\n" +
                "armazena-as em um vetor;\n" +
                "e imprima os números lidos:\n");


        int[] numeros = new int[10];
        Scanner entrada = new Scanner(System.in);


        for (int i = 0; i < 10; i++) {
            System.out.printf("Digite o numero %d: ", i + 1);
            numeros[i] = entrada.nextInt();
        }


        for (int i = 0; i < 10; i++) {
            System.out.printf("\nnumero: %d = %d ", i + 1, numeros[i]);
        }


        entrada.close();
    }
}
