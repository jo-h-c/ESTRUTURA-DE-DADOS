package atividade2.q1;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] nomes = new String[10];
        int i;

        for(i=0 ; i<10 ;i++){
            System.out.println("digite um nome: ");
            nomes[i] = scan.nextLine();
        }

        Arrays.sort(nomes);

        System.out.println("os nomes em ordem alfabetica: ");
        for(String nome : nomes){
            System.out.println(nome);
        }
    }
}
