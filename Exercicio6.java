//JOSEPH ALI GALARRAGA JIMENEZ

public class Exercicio6 {
    public static void main (String[] args){

        System.out.println("EXERCÍCIO 6 - Leia dois vetores: A (de tamamnho 4) e B (de tamanho7). \n" +
                "construa um terceiro vetor que seja a junção de A e B;\n" +
                "colocar os elementos de A, e em sequência, colocar os elementos de B\n");

        //FEITO EM SALA DE AULA;

        int [] A = {10,20,30,40};
        int [] B = {11, 12, 20, 22, 69, 24, 88};
        int [] C = new int [A.length + B.length];


        //Copiando os elementos de A para C
        for (int i = 0; i < A.length; i++){
            C[i] = A[i];
        }


        // Copiando os elementos de B em C (a partir do final de A)
        for (int i = 0; i < B.length; i++){
            C[A.length + i] = B[i];
        }


        //Exibindo os vetores


        //Exibindo o vetor A
        System.out.println("Vetor A: ");
        for (int valor : A) {
            System.out.println(valor + " ");
        }
        //Exibindo o vetor B
        System.out.println("Vetor B: ");
        for (int valor : B) {
            System.out.println(valor + " ");
        }
        //Exibindo o vetor C
        System.out.println("Vetor C: ");
        for (int valor : C) {
            System.out.println(valor + " ");
        }






    }
}
