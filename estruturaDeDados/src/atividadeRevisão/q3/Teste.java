package atividadeRevisão.q3;

import java.util.Arrays;

public class Teste {
    public static void main(String[] args) {
        int[] vetor1 = new int[3];
        int[] vetor2 = new int[3];

        vetor1[0] = 4;
        vetor1[1] = 2;
        vetor1[2] = 3;

        vetor2[0] = 6;
        vetor2[1] = 9;
        vetor2[2] = 11;

        Metodos novoVetor = new Metodos();

        System.out.println("aqui está o novo vetor: ");
        System.out.println(Arrays.toString(novoVetor.juntarVetores(vetor1, vetor2)));
    }
}
