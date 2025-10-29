import java.util.Scanner;
//JOSEPH ALI GALARRAGA JIMENEZ

public class Exercicio3 {
    public static void main(String[] args) {


        System.out.println("EXERCÍCIO 3 - Leia 5 nomes de pessoas e armazene-os em um vetor\n" +
                "imprima os nomes do último para o primeiro;\n" +
                "imprima o primeiro e o último nome armazenado:\n");

        String[] nomes = new String[5];
        Scanner entrada = new Scanner(System.in);


        for (int i = 0; i < 5; i++) {
            System.out.printf("Digite o nome %d: ", i + 1);
            nomes[i] = entrada.nextLine();
        }

        System.out.println("Nomes do último para o primeiro");
        for (int i = 4; i >= 0; i--) {
            System.out.println("nome: "+nomes[i]);
        }

        System.out.println("primeiro nome: "+nomes[0]);
        System.out.println("último nome: "+nomes[4]);


    }
}
