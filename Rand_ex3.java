import java.util.Random;
//JOSEPH ALI GALARRAGA JIMENEZ

public class Rand_ex3 {
    public static void main(String[] args) {

        System.out.println("Sorteie 10 números inteiros e armazene-os em um vetor." +
                "Percorra o vetor e encontre o menor elemento." +
                "Sorteie números de 1 e 10.");

        Random sorteio = new Random();
        int[] numeros = new int[10];
        int menor;

        System.out.println("Números sorteados:");

        for (int i = 0; i < 10; i++) {
            numeros[i] = sorteio.nextInt(10) + 1; // sorteia entre 1 e 10
            System.out.print(numeros[i] + " ");
        }
        menor = numeros[0];

        for (int i = 1; i < 10; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("\n\nO menor número sorteado foi: " + menor);


    }
}