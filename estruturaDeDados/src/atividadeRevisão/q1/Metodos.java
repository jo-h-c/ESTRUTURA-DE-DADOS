package atividadeRevisão.q1;

import java.util.Arrays;
import java.util.Scanner;

public class Metodos {
    private Scanner scan = new Scanner(System.in);
    private String[] nomes = new String[10];
    private String nome;
    private int i;

    public void lerNomes(){
        for(i=0; i<10; i++){
            nome = scan.nextLine();
            nomes[i] = nome;
        }
    }

    public void ordemAlfabetica(){
        Arrays.sort(nomes);
        System.out.println(Arrays.toString(nomes));
    }
    
    public void imprimirNomes(){
        System.out.println(Arrays.toString(nomes));
    }
}
