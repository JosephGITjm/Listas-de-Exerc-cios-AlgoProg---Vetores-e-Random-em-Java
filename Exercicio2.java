import java.util.Scanner;
//JOSEPH ALI GALARRAGA JIMENEZ

public class Exercicio2 {
    public static void main(String[] args) {


        System.out.println("EXERCÍCIO 2 - Leia 10 números inteiros e armazene-os em um vetor\n" +
                "Faça um laço par imprimir os elementos pares;\n" +
                "eFaça um laço par imprimir os elementos ímpares:\n");


        int[] numeros = new int[10];
        Scanner leitor = new Scanner(System.in);

        int pares, impares;

        for (int i = 0; i < 10; i++){
            System.out.printf("número %d = ", i + 1);
            numeros[i] = leitor.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            if (numeros[i] %2 == 0){
                System.out.printf("par = %d\n", numeros[i]);
            }
            else if (numeros[i] %2 != 0){
                System.out.printf("ímpar = %d\n", numeros[i]);
            }



        }




    }
}