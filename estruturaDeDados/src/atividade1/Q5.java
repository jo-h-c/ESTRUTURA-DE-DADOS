package atividade1;

import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num;

        System.out.println("digite um numero: ");
        num = scan.nextInt();

        if(num%2 == 0){
            System.out.println("o número que voce digitou é par");
        } else {
            System.out.println("o numero que voce digitou é impar");
        }

        if((num%2 != 0 || num%3 != 0 || num%3 == 0) && (num==2 || num==3 || num ==5)){
            System.out.println("e esse número é primo");
        } else {
            System.out.println("e ess número não é primo");
        }
    }
}
