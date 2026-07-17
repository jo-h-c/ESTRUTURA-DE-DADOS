package atividade2.q2;

import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] num = new int[10];
        int i;
        int result;

        for(i=0; i<10; i++){
            System.out.println("digite um numero: ");
            num[i] = scan.nextInt();
        }

        Soma soma = new Soma();
        result = soma.calculo(num);

        System.out.println("a soma é " + result);
    }
}
