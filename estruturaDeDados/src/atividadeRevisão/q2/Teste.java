package atividadeRevisão.q2;

public class Teste {
    public static void main(String[] args) {
        Metodos listaNumeros = new Metodos();

        System.out.println("digite os numeros que vc quer armazenar no vetor: ");
        listaNumeros.inserirNumeros();

        System.out.println("a soma dos numeros que voce digitou é: ");
        System.out.println(listaNumeros.somarNumeros());
    }
}
