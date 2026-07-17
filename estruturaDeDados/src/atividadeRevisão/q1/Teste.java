package atividadeRevisão.q1;

public class Teste {
    public static void main(String[] args) {
        Metodos listaNomes = new Metodos();

        System.out.println("digite os nomes que voce quer colocar no vetor: ");
        listaNomes.lerNomes();

        System.out.println("esses são os nomes armazenados no vetor: ");
        listaNomes.imprimirNomes();

        System.out.println("nomes em ordem alfabética: ");
        listaNomes.ordemAlfabetica();
    }
}
