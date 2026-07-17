package atividadeRevisão.q3;

public class Metodos {
    public int[] juntarVetores(int[] vetor1, int[] vetor2){
        int tamanhoFinal = vetor1.length + vetor2.length;
        int [] vetorNovo = new int[tamanhoFinal];

        System.arraycopy(vetor1, 0, vetorNovo, 0, vetor1.length);
        System.arraycopy(vetor2, 0, vetorNovo, vetor1.length, vetor2.length);

        return vetorNovo;
    }
}
